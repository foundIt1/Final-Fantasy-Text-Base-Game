public abstract class Character {
  private int hp;
  private int mp;
  private int maxmp;
  private int maxhp;
  private int strength;
  private int speed;
  private int intelligence;
  private int defense;
  private String name;
  private int basic = 4;
    
   /* Constructing a Rogue object
   * @param HP            -The character's health capacity
   * @param MP            -The character's magic  capacity
   * @param Strength      -The character's strength
   * @param Speed         -The character's speed
   * @param Intelligence  -The character's intelligence 
   * @param Def           -The character's defense           */
    public Character(int hp, int mp, int strength, int speed, int intelligence, int defense, String name) {
    this.hp = hp;
    this.maxhp = hp;
    this.mp = (100 * mp)/10;
    this.maxmp = (100 * mp)/10;
    this.strength = strength;
    this.speed = speed;
    this.intelligence = intelligence;
    this.defense = defense;
    this.name = name;
  }
  
  //Get char HP
  public int GetHp() {
    return this.hp;
  }

  public void SetHp(int hp){
    if (hp > this.maxhp) {
      this.hp = this.maxhp;
    } else {
      this.hp = hp;
    }
  }
  
  //Get char MP
  public int GetMp() {
    return this.mp;
  }
  
  //Set char MP
  public void SetMP(int mp){
    this.mp = mp;
  }
  
  //Get char Strength
  public int GetStrength() {
    return this.strength;
  }
  
  //Get char Speed
  public int GetSpeed() {
    return this.speed;
  }
  
  //Get char Intelligence
  public int GetIntelligence() {
    return this.intelligence;
  }
  
  //Get char Defense
  public int GetDefense(){
    return this.defense;
  }

  public String GetName() {
    return this.name;
  }

  public int GetMaxHp() {
    return this.maxhp;
  }

  public int GetMaxMp() {
    return this.maxmp;
  }

  public void basicAttack(Character a, Character b) {
    b.SetHp(b.GetHp() - b.CalcDefense(basic, a.CalcAttack(basic, a)));
  }
  
  //Calc the amount of damage taken
  public abstract int CalcAttack(int a, Character b);
  
  //Calc the heal for ability or potion type
  public abstract int CalcHeal(int type);

  public abstract int CalcDefense(int type, int dmg);

  public abstract void ability(Character a, Character b);

  public abstract String GetAbility();

}