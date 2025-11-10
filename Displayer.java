public class Displayer {
  
  /*
   * @param player - player 1 or 2
   * 
   * @param a - first char
   * 
   * @param b - second char
   * 
   * @param c - third char
   * 
   * @param d - forth char
   * 
   * @param e - fifth char
   * 
   * @param f - sixth char
   */
  public void BattleHud(Player player) {
    System.out.println("                     hp     mp");
    for (int i = 0; i < player.battleUnit.length; i++) {
      System.out.println("================================");
      
      //alive char print
      if( player.battleUnit[i] != null) {
        System.out.printf("|%15s%5d/%3d%5d |\n", player.battleUnit[i].GetName(), player.battleUnit[i].GetHp(), player.battleUnit[i].GetMaxHp(),
                          player.battleUnit[i].GetMp()); 
      } 
      else { //dead char print
        System.out.printf("|%15s%5s             |\n", " ", "dead"); 
      }
    }
    System.out.println("================================");
    System.out.println("1. Attack");
    System.out.printf("2. %8s\n", player.GetCurrChar().GetAbility());
    System.out.println("3. Items");
  }
  
  /*
   * dmg dealt screen
   * 
   * @param dmg - amount of dmg
   */
  public void TurnEnd(int dmg) {
    System.out.println("===================");
    System.out.println("|  You dealt " + dmg + "     |");
    System.out.println("===================");
  }
  
  // Victory Screen
  public void VictoryScreen() {
    System.out.println("============");
    System.out.println("| You win  |");
    System.out.println("============");
  }
  
  // Character death
  public void CharDeath(Character[] battleUnit) {
    // issue with this line
    for (int i = 0; battleUnit[i].GetHp() < 0; i++) {
      System.out.println("============");
      System.out.println("|   " + battleUnit[i].GetName() + "   |");
      System.out.println("============");
    }
  }
}