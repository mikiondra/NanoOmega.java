import java.util.Random;
import java.util.Scanner;

/**
 * Class of passive type of Enemy
 */

public class PassiveEnemy extends Enemy  {

    public PassiveEnemy(int HP, int strength, int intelligence, boolean firstTurn) {
        super(HP, strength, intelligence, firstTurn);
    }


    Scanner sc = new Scanner(System.in);

    /**
     * Method, which returns type of entity
     * @return Type in String form
     */

    @Override
    protected String getType() {
       return "Passive";
    }


    /**
     * Method for dealing damage via slash
     * @return Damage, which will hurt Player
     */

    public int Slash() {
        Random rd =new Random();
        int damage = 0;
        switch (strength){
            case 1:
                damage = rd.nextInt(1,3);
                break;
            case 2:
                damage = rd.nextInt(2,4);
                break;
            case 3:
                damage = rd.nextInt(3,5);
                break;
        }
        return damage;
    }

    /**
     * Method for dealing damage via fireball
     * @return Damage, which will hurt Player
     */

    public int Fireball() {
        Random rd =new Random();
        int damage = 0;
        switch (intelligence){
            case 1:
                damage = rd.nextInt(4,7);
                break;
            case 2:
                damage = rd.nextInt(5,8);
                break;
            case 3:
                damage = rd.nextInt(6,9);
                break;
        }
        return damage;
    }

    @Override
    public String toString() {
        return "PassiveEnemy{" +
                ", HP=" + HP +
                ", strength=" + strength +
                ", intelligence=" + intelligence +
                '}';
    }
}
