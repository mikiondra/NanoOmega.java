/**
 * Class of  mother Enemy, which upon other enemies classes takes
 */

public abstract class Enemy {

    protected int HP;
    protected int strength;
    protected int intelligence;
    protected boolean firstTurn;


    public Enemy(int HP, int strength, int intelligence, boolean firstTurn) {
        this.HP = HP;
        this.strength = strength;
        this.intelligence = intelligence;
        this.firstTurn = firstTurn;
    }

    public Enemy() {
    }

    public int getHP() {
        return HP;
    }

    public void setHP(int HP) {
        this.HP = HP;
    }


    public int getStrength() {
        return strength;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public void setIntelligence(int intelligence) {
        this.intelligence = intelligence;
    }

    public boolean isFirstTurn() {
        return firstTurn;
    }

    public void setFirstTurn(boolean firstTurn) {
        this.firstTurn = firstTurn;
    }

    /**
     * Method, which returns type of entity
     * @return Type in String form
     */

    protected abstract String getType();

    /**
     * Method, which hurts Enemy
     * @param p = Player entity
     * @param e = Enemy entity
     * @return Remaining health of Enemy
     */


    /**
     * Method for dealing damage via slash
     * @return Damage, which will hurt Player
     */

    protected abstract int Slash();

    /**
     * Method for dealing damage via fireball
     * @return Damage, which will hurt Player
     */

    protected abstract int Fireball();

    @Override
    public String toString() {
        return "Enemy{" +
                "HP=" + HP +
                ", strength=" + strength +
                ", intelligence=" + intelligence +
                ", firstTurn=" + firstTurn +
                '}';
    }
}
