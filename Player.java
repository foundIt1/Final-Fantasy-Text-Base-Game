public class Player {

    Character[] battleUnit;
    private Character currCharacter;
    private int id;

    public Player(int id, Character a, Character b, Character c) {
        this.id = id;
        this.battleUnit = new Character[3];
        this.battleUnit[0] = a;
        this.battleUnit[1] = b;
        this.battleUnit[2] = c;
    }

    public int GetPlayerId() {
        return this.id;
    }

    public void SetCurrChar(int option) {
        this.currCharacter = this.battleUnit[option];
    }

    public Character GetCurrChar() {
        return this.currCharacter;
    }

    public void KillChar() {
        for (int i = 0; i < this.battleUnit.length; i++) {
            if (this.battleUnit[i].GetHp() <= 0) {
                this.battleUnit[i] = null;
            }
        }
    }
}
