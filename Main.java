import java.util.Scanner;

public class Main {
    /**
     * @param args
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BattleSystem bs;
        Displayer dp = new Displayer();
        Character[] selection = new Character[12];
        Character CloudStrife = new Warrior(100, 9, 8, 4, 9, 6, "Cloud Strife");
        Character SquallLeonhart = new Warrior(120, 5, 8, 5, 6, 10, "Squall Leonhart");
        Character Sephiroth = new Rogue(100, 3, 10, 9, 5, 3, "Sephiroth");
        Character Noctis = new Mage(70, 8, 4, 5, 9, 7, "Noctis");
        Character Lightning = new Warrior(96, 5, 7, 4, 6, 8, "Lightning");
        Character WarriorOfLight = new Mage(85, 6, 9, 4, 7, 9, "Warrior Of Light");
        Character Nine = new Warrior(100, 9, 2, 3, 7, 10, "Nine");
        Character ViviOrnitier = new Mage(86, 8, 2, 8, 10, 3, "Vivi Ornitier");
        Character AerithGainsborough = new Mage(90, 10, 1, 6, 8, 10, "Aerith Gainborough");
        Character Zidane = new Rogue(110, 3, 6, 2, 4, 6, "Zidane");
        Character Shadow = new Rogue(90, 3, 7, 2, 7, 8, "Shadow");
        Character Balthier = new Rogue(75, 9, 8, 1, 6, 1, "Balthier");
        selection[0] = CloudStrife;
        selection[1] = SquallLeonhart;
        selection[2] = Sephiroth;
        selection[3] = Noctis;
        selection[4] = Lightning;
        selection[5] = WarriorOfLight;
        selection[6] = Nine;
        selection[7] = ViviOrnitier;
        selection[8] = AerithGainsborough;
        selection[9] = Zidane;
        selection[10] = Shadow;
        selection[11] = Balthier;
        boolean temp = true;
        boolean temp2, temp3;
        String ff = "Final Fantasy Knockoff";
        int select;
        int pick1, pick2, pick3, pick4, pick5, pick6;
        final int Fireball = 1;
        final int Water = 2;
        final int Thunder = 3;

        while (temp) {
            System.out.println("==============================");
            System.out.printf("| %25s  |\n", ff);
            System.out.println("==============================");
            System.out.println("1.  Start Game");
            System.out.println("2.  Quit");
            System.out.print("Please select: ");
            select = input.nextInt();
            if (select == 1) {
                temp = false;
                System.out.println("Choose your character!");
                for (int i = 0; i < selection.length; i++) {
                    System.out.println("--------------------");
                    System.out.println((i + 1) + ".  " + selection[i].GetName());
                }
                System.out.println("--------------------");
                System.out.println("Player 1, please pick your character.");
                System.out.print("Pick your 1st character: ");
                pick1 = input.nextInt();
                temp2 = true;
                while (temp2) {
                    if (pick1 > 0 && pick1 <= selection.length) {
                        pick1 -= 1;
                        temp2 = false;
                    } else {
                        System.out.print("Invalid number entered! Pick your character again: ");
                        pick1 = input.nextInt();
                    }
                }
                System.out.print("Choose your 2nd character: ");
                pick2 = input.nextInt();
                temp2 = true;
                while (temp2) {
                    if (pick2 > 0 && pick2 <= selection.length) {
                        pick2 -= 1;
                        temp2 = false;
                    } else {
                        System.out.print("Invalid number entered! Pick your character again: ");
                        pick2 = input.nextInt();
                    }
                }
                System.out.print("Choose your 3rd character: ");
                pick3 = input.nextInt();
                temp2 = true;
                while (temp2) {
                    if (pick3 > 0 && pick3 <= selection.length) {
                        pick3 -= 1;
                        temp2 = false;
                    } else {
                        System.out.print("Invalid number entered! Pick your character again: ");
                        pick3 = input.nextInt();
                    }
                }
                System.out.print("Choose your 1st character player 2: ");
                pick4 = input.nextInt();
                temp2 = true;
                while (temp2) {
                    if (pick4 > 0 && pick4 <= selection.length) {
                        pick4 -= 1;
                        temp2 = false;
                    } else {
                        System.out.print("Invalid number entered! Pick your character again: ");
                        pick4 = input.nextInt();
                    }
                }
                System.out.print("Choose your 2nd character player 2: ");
                pick5 = input.nextInt();
                temp2 = true;
                while (temp2) {
                    if (pick5 > 0 && pick5 <= selection.length) {
                        pick5 -= 1;
                        temp2 = false;
                    } else {
                        System.out.print("Invalid number entered! Pick your character again: ");
                        pick5 = input.nextInt();
                    }
                }
                System.out.print("Pick your 3rd character player 2: ");
                pick6 = input.nextInt();
                temp2 = true;
                while (temp2) {
                    if (pick6 > 0 && pick6 <= selection.length) {
                        pick6 -= 1;
                        temp2 = false;
                    } else {
                        System.out.print("Invalid number entered! Pick your character again: ");
                        pick6 = input.nextInt();
                    }
                }
                bs = new BattleSystem(selection[pick1], selection[pick2], selection[pick3], selection[pick4],
                        selection[pick5], selection[pick6]);
                temp3 = true;
                do {
                    for (int i = 0; i < bs.getCurrPlayer().battleUnit.length; i++) {
                        if (bs.getCurrPlayer().battleUnit[i] != null) {
                            System.out.println("--------------------");
                            System.out.println((i + 1) + ". " + bs.getCurrPlayer().battleUnit[i].GetName());
                        } else {
                            System.out.println("--------------------");
                            System.out.println("Dead");
                        }
                    }
                    System.out.println("--------------------");
                    System.out.print("Choose your character to use: ");
                    int charSelect = input.nextInt();
                    temp2 = true;
                    while (temp2) {
                        if (charSelect > 0 && charSelect < 4) {
                            bs.SetCurrChar(charSelect - 1);
                            temp2 = false;
                        } else {
                            System.out.print("Invalid number entered, please pick a number between 1-3: ");
                            charSelect = input.nextInt();
                        }
                    }
                    dp.BattleHud(bs.getCurrPlayer());
                    System.out.print("Pick an option: ");
                    int toDo = input.nextInt();
                    temp2 = true;
                    while (temp2) {
                        if (toDo > 0 && toDo < 4) {
                            if (toDo == 1) {
                                System.out.println("Opponent's Character lineup");
                                for (int i = 0; i < bs.getOtherPlayer().battleUnit.length; i++) {
                                    System.out.println("--------------------");
                                    System.out.println((i + 1) + ". " + bs.getOtherPlayer().battleUnit[i].GetName());
                                }
                                System.out.println("--------------------");
                                System.out.print("Choose a character to attack: ");
                                int choice = input.nextInt();
                                boolean temp4 = true;
                                while (temp4) {
                                    if (choice > 0 && choice < 4) {
                                        choice -= 1;
                                        bs.Combat(bs.getCurrChar(), bs.getOtherPlayer().battleUnit[choice], 2);
                                        bs.getCurrPlayer().KillChar();
                                        bs.getOtherPlayer().KillChar();
                                        if (bs.isWin() == true) {
                                            dp.VictoryScreen();
                                            temp3 = false;
                                        }
                                        bs.RegenMana();
                                        if (bs.getCurrChar() instanceof Warrior) {
                                            dp.TurnEnd(bs.getOtherPlayer().battleUnit[choice].CalcDefense(Fireball,
                                                    bs.getCurrChar().CalcAttack(Fireball,
                                                            bs.getOtherPlayer().battleUnit[choice])));
                                        } else if (bs.getCurrChar() instanceof Rogue) {
                                            dp.TurnEnd(bs.getOtherPlayer().battleUnit[choice].CalcDefense(Water,
                                                    bs.getCurrChar().CalcAttack(Water,
                                                            bs.getOtherPlayer().battleUnit[choice])));
                                        } else {
                                            dp.TurnEnd(bs.getOtherPlayer().battleUnit[choice].CalcDefense(Thunder,
                                                    bs.getCurrChar().CalcAttack(Thunder,
                                                            bs.getOtherPlayer().battleUnit[choice])));
                                        }
                                        dp.TurnEnd(bs.getOtherPlayer().battleUnit[choice].CalcDefense(2, bs
                                                .getCurrChar().CalcAttack(2, bs.getOtherPlayer().battleUnit[choice])));
                                        bs.SwitchPlayers();
                                        System.out.println("SWITCHED PLAYERS!!");
                                        temp4 = false;
                                        temp2 = false;
                                    } else {
                                        System.out.print("Invalid number entered, please pick a number between 1-3: ");
                                        choice = input.nextInt();
                                    }
                                }
                            } else if (toDo == 2) {
                                if (bs.getCurrChar().GetMp() >= 25) {
                                    System.out.println("Opponent's Character lineup");
                                    for (int i = 0; i < bs.getOtherPlayer().battleUnit.length; i++) {
                                        System.out.println("--------------------");
                                        System.out
                                                .println((i + 1) + ". " + bs.getOtherPlayer().battleUnit[i].GetName());
                                    }
                                    System.out.println("--------------------");
                                    System.out.print("Choose a character to attack: ");
                                    int choice = input.nextInt();
                                    boolean temp4 = true;
                                    while (temp4) {
                                        if (choice > 0 && choice < 4) {
                                            choice -= 1;
                                            bs.Combat(bs.getCurrChar(), bs.getOtherPlayer().battleUnit[choice], 1);
                                            bs.getCurrPlayer().KillChar();
                                            bs.getOtherPlayer().KillChar();
                                            if (bs.isWin() == true) {
                                                dp.VictoryScreen();
                                                temp3 = false;
                                            }
                                            bs.RegenMana();
                                            if (bs.getCurrChar() instanceof Warrior) {
                                                dp.TurnEnd(bs.getOtherPlayer().battleUnit[choice].CalcDefense(Fireball,
                                                        bs.getCurrChar().CalcAttack(Fireball,
                                                                bs.getOtherPlayer().battleUnit[choice])));
                                            } else if (bs.getCurrChar() instanceof Rogue) {
                                                dp.TurnEnd(bs.getOtherPlayer().battleUnit[choice].CalcDefense(Water,
                                                        bs.getCurrChar().CalcAttack(Water,
                                                                bs.getOtherPlayer().battleUnit[choice])));
                                            } else {
                                                dp.TurnEnd(bs.getOtherPlayer().battleUnit[choice].CalcDefense(Thunder,
                                                        bs.getCurrChar().CalcAttack(Thunder,
                                                                bs.getOtherPlayer().battleUnit[choice])));
                                            }
                                            bs.SwitchPlayers();
                                            System.out.println("SWITCHED PLAYERS!!");
                                            temp4 = false;
                                            temp2 = false;
                                        } else {
                                            System.out.print(
                                                    "Invalid number entered, please pick a number between 1-3: ");
                                            choice = input.nextInt();
                                        }
                                    }
                                } else {
                                    System.out.println("Current Character doesn't have enough Mana to do that!");
                                    temp2 = false;
                                }
                            } else if (toDo == 3) {
                                if (bs.getCurrChar() instanceof Mage) {
                                    System.out.println("Inventory");
                                    System.out.println("--------------------");
                                    System.out.println("0.  Healing Ability (Only for mages)");
                                    System.out.println("1.  Healing potion");
                                    System.out.println("2.  Exit");
                                    System.out.print("Your option: ");
                                } else {
                                    System.out.println("Inventory");
                                    System.out.println("--------------------");
                                    System.out.println("1.  Healing potion");
                                    System.out.println("2.  Exit");
                                    System.out.print("Your option: ");
                                }
                                int choice = input.nextInt();
                                do {
                                    if (choice == 1) {
                                        bs.getCurrChar().SetHp(bs.getCurrChar().GetHp() + bs.getCurrChar().CalcHeal(2));
                                        temp2 = false;
                                    } else if (choice == 2) {
                                        temp2 = false;
                                    } else if (choice == 0) {
                                        if (bs.getCurrChar() instanceof Mage) {
                                            bs.getCurrChar()
                                                    .SetHp(bs.getCurrChar().GetHp() + bs.getCurrChar().CalcHeal(1));
                                            temp2 = false;
                                        } else {
                                            System.out.println("You're not using a Mage!");
                                            temp2 = false;
                                        }
                                    } else {
                                        System.out
                                                .println("Invalid number entered, please enter a number between 1-2!");
                                        choice = input.nextInt();
                                    }
                                } while (temp2);
                            }
                        } else {
                            System.out.print("Invalid number entered, please pick a number between 1-3: ");
                            toDo = input.nextInt();
                        }
                    }
                } while (temp3);
            } else if (select == 2) {
                System.out.println("Thank you for playing!");
                break;
            } else {
                temp = false;
                System.out.println("Invalid number entered!");
                temp = true;
            }
        }
    }
}