public class BattleSystem {

    private Player[] allPlayer;
    private Player currPlayer;
    private Character currChar;
    private final int fireball = 1;
    private final int water = 2;
    private final int thunder = 3;
    private final int basic = 4;

    public BattleSystem(Character a, Character b, Character c, Character d, Character e, Character f) {
        this.allPlayer = new Player[2];
        this.allPlayer[0] = new Player(1, a, b, c);
        this.allPlayer[1] = new Player(2, d, e, f);
        this.currPlayer = this.allPlayer[0];
    }

    public Player getCurrPlayer() {
        return this.currPlayer;
    }

    public Player getOtherPlayer() {
        if (this.currPlayer == this.allPlayer[0]) {
            return this.allPlayer[1];
        } else {
            return this.allPlayer[0];
        }
    }

    public void SetCurrChar(int option) {
        this.currPlayer.SetCurrChar(option);
        this.currChar = this.currPlayer.GetCurrChar();
    }

    public Character getCurrChar() {
        return this.currChar;
    }

    public void SwitchPlayers() {
        if (this.currPlayer == this.allPlayer[0]) {
            this.currPlayer = this.allPlayer[1];
        } else {
            this.currPlayer = this.allPlayer[0];
        }
    }

    public void RegenMana() {
        for (int i = 0; i < getCurrPlayer().battleUnit.length; i++) {
            if (getCurrPlayer().battleUnit[i] != null) {
                if (getCurrPlayer().battleUnit[i].GetMp() + 15 > getCurrPlayer().battleUnit[i].GetMaxMp()) {
                    getCurrPlayer().battleUnit[i].SetMP(getCurrPlayer().battleUnit[i].GetMaxMp());
                } else {
                    getCurrPlayer().battleUnit[i].SetMP(getCurrPlayer().battleUnit[i].GetMp() + 15);
                }
            }
        }
        for (int j = 0; j < getOtherPlayer().battleUnit.length; j++) {
            if (getOtherPlayer().battleUnit[j] != null) {
                if (getOtherPlayer().battleUnit[j].GetMp() + 15 > getOtherPlayer().battleUnit[j].GetMaxMp()) {
                    getOtherPlayer().battleUnit[j].SetMP(getOtherPlayer().battleUnit[j].GetMaxMp());
                } else {
                    getOtherPlayer().battleUnit[j].SetMP(getOtherPlayer().battleUnit[j].GetMp() + 15);
                }
            }
        }
    }

    public void Combat(Character a, Character b, int type) {
        if (type == 1) {
            a.ability(a, b);
        } else if (type == 2) {
            a.basicAttack(a, b);
        }
    }

    public boolean isWin() {
        if (this.currPlayer == this.allPlayer[0]) {
            for (int i = 0; i < this.allPlayer[1].battleUnit.length; i++) {
                if (this.allPlayer[1].battleUnit[i] != null) {
                    return false;
                }
            }
            return true;
        } else {
            for (int i = 0; i < this.allPlayer[0].battleUnit.length; i++) {
                if (this.allPlayer[0].battleUnit[i] != null) {
                    return false;
                }
            }
            return true;
        }
    }
}
