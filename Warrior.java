public class Warrior extends Character {
  private final int fireball = 1;
  private final int water = 2;
  private final int thunder = 3;
  private final int basic = 4;
  private final String ability = "Fireball";

  /*
   * Constructing a Warrior object
   * 
   * @param HP - The character's health capacity
   * 
   * @param MP - The character's magic capacity
   * 
   * @param Strength - The character's strength
   * 
   * @param Speed - The character's speed
   * 
   * @param Intelligence - The character's intelligence
   * 
   * @param Def - The character's defense
   */
  public Warrior(int hp, int mp, int strength, int speed, int intelligence, int defense, String name) {
    super(hp, mp, strength, speed, intelligence, defense, name);
  }

  /*
   * @override
   * 
   * @param type - The type of heal (ability or potion)
   * return - return the amount of heals
   * - return 0 if the type is wrong
   */
  public int CalcHeal(int type) {
    int heal = 0;
    if (type == 1) {
      SetMP(GetMp() - 15);
      heal = (int) (GetIntelligence() * 0.25);
      return heal;
    } else if (type == 2) {
      heal = 25;
      return heal;
    }
    return 0;
  }

  public String GetAbility() {
    return this.ability;
  }

  /*
   * @override
   * 
   * @param type - The type of attack (ability or basic)
   * return - return the amount of dmg done
   * - return 0 if type is wrong
   */
  public int CalcAttack(int type, Character a) {
    double dmg;
    if (type == fireball) {
      dmg = ((100 * GetIntelligence()) / 10);
      return (int) dmg;
    } else if (type == basic) {
      dmg = (25 * a.GetStrength()) / 10.0;
      return (int) dmg;
    } else {
      return 0;
    }
  }

  /*
   * @param type - ability or basic
   * 
   * @param dmg - the original dmg dealt
   * return - the amount of dmg dealt after calc defense
   */
  public int CalcDefense(int type, int dmg) {
    int reduced;
    if (type == fireball) {
      return ((dmg * (10 - GetDefense())) / 10);
    } else if (type == water) {
      reduced = (int) ((dmg * (10 - GetDefense())) / 10 * 1.5);
      return reduced;
    } else if (type == thunder) {
      reduced = (int) ((dmg * (10 - GetDefense())) / 10 * 0.5);
      return reduced;
    } else if (type == basic) {
      reduced = (int) ((dmg * (10 - GetDefense())) / 10);
      return reduced;
    } else {
      return 0;
    }
  }


  //fireball ability
  public void ability(Character a, Character b) {
    a.SetMP(this.GetMp() - 25);
    b.SetHp(b.GetHp() - b.CalcDefense(fireball, a.CalcAttack(fireball, a)));
  }

}