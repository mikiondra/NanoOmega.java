import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

/**
 * Class of entity, which player plays as
 */

public class Player  {

    private int HP;
    private int strength;
    private int intelligence;
    private int luck;

    Scanner sc =new Scanner(System.in);

    public Player(int HP, int strength, int intelligence, int luck) {
        this.HP = HP;
        this.strength = strength;
        this.intelligence = intelligence;
        this.luck = luck;
    }

    public Player() {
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

    public int getLuck() {
        return luck;
    }

    public void setLuck(int luck) {
        this.luck = luck;
    }

    /**
     * Method for dealing damage via slash
     * @return Damage will hurt enemies
     */

    public int Slash() {
        Random rd = new Random();
        int damage = 0;
        switch (strength) {
            case 1:
                damage = rd.nextInt(2,4) ;
                break;
            case 2:
                damage = rd.nextInt(3,6);
                break;
            case 3:
                damage = rd.nextInt(4,7);
                break;
        }
        return damage;
    }

    /**
     * Method for dealing damage via fireball
     * @return Damage will hurt enemies
     */

    public int Fireball() {
        int damage = 0;
        switch (intelligence){
            case 1:
                damage = 4;
                break;
            case 2:
                damage = 5;
                break;
            case 3:
                damage = 6;
                break;
        }
        return damage;
    }

    /**
     * Method for dealing damage via sneaky hit
     * @return Damage will hurt enemies
     */

    public int SneakyHit(){
        int damage = 0;
        Random rd = new Random();
        switch (luck){
            case 1:
            damage = rd.nextInt(1,6);
            break;
            case 2:
                damage = rd.nextInt(2,8);
                break;
            case 3:
                damage = rd.nextInt(3,10);
                break;
        }
        return damage;
    }


    /**
     * Method, which hurts Player
     * @param p = Player entity
     * @param e = Enemy entity
     * @return Remaining health of Player
     */

    public int getHitted(Player p, Enemy e  ){
        int damage = 0;
        int attack = 0;
        Random rd = new Random();
        attack = rd.nextInt(0,2);
        switch (attack){
            case 0:
                damage = e.Slash();
                p.setHP(p.HP - damage);
                System.out.println("Nepritel pouzil Slash.");
                System.out.println("Byl jsi zazazen.");
                System.out.println("Udelane poskozeni: " + damage);
                System.out.println();
                break;
                case 1:
                    damage = e.Fireball();
                    p.setHP(p.HP -damage);
                    System.out.println("Nepritel pouzil Fireball.");
                    System.out.println("Byl jsi zazazen.");
                    System.out.println("Udelane poskozeni: " + damage);
                    System.out.println();
                    break;
            default: System.out.println("Nepritel je unaveny, tah preskocil.");
        }
        return  p.getHP();
    }

    /**
     * Method, which returns Players health
     * @param p = Player entity
     */

    public void Heal(Player p){
       if(p.HP <= 10){
           p.setHP(p.getHP()+5);
           System.out.println("Zdravi se naplnilo.");
           System.out.println();
       }else{
           System.out.println("Mas plne zdravi.");
           System.out.println();
        }
    }

    /**
     * Method, which allows Player to upgrade their attributes
     * @param p = Player entity
     */

    public void AttributesUpgrade(Player p) throws Exception{
        try {
            System.out.println("Ziskavas bod dovednosti.");
            System.out.println("Kde to pouziles?");
            System.out.println("1) HP  2)  strength  3) intelligence  4) luck:");
            int perkPick = sc.nextInt();
            System.out.println();
            switch (perkPick) {
                case 1:
                    System.out.println("Zdravi se vylepsilo");
                    p.setHP(p.HP + 1);
                    System.out.println();
                    break;
                case 2:
                    if (p.getStrength() == 3) {
                        System.out.println("Dovednost je na maximu.");
                        System.out.println("Bod dovednosti je ztracen.");
                        System.out.println();
                    } else {
                        System.out.println("Sila se vylepsila");
                        System.out.println();
                        p.setStrength(p.strength + 1);
                    }
                    break;
                case 3:
                    if (p.getIntelligence() == 3) {
                        System.out.println("Dovednost je na maximu.");
                        System.out.println("Bod dovednosti je ztracen.");
                        System.out.println();
                    } else {
                        System.out.println("Inteligence se vylepsila");
                        System.out.println();
                        p.setIntelligence(p.intelligence + 1);
                    }
                    break;
                case 4:
                    if (p.getLuck() == 3) {
                        System.out.println("Dovednost je na maximu.");
                        System.out.println("Bod dovednosti je ztracen.");
                        System.out.println();
                    } else {
                        System.out.println("Stesti se vylepsilo");
                        System.out.println();
                        p.setLuck(p.luck + 1);
                    }
                    break;
                default:
                    System.out.println("Nevybral si zadnou dovednost, ztracis bod dovednosti.");
                    System.out.println();
            }
        }catch(InputMismatchException e){
            sc.nextLine();
            System.out.println("Stavas se dovednosti.");
        }
    }

    /**
     * Method, which allows Player to attack Enemies
     * @param p = Player entity
     * @param e = Enemy entity
     * @return Enemy's health
     */

    public int Attack(Player p , Enemy e) throws Exception{
        try {
            int damage = 0;
            System.out.println("Vyber si utok.");
            System.out.println("1) Slash  2) Fireball 3) Sneaky hit");
            int attack = sc.nextInt();
            switch (attack) {
                case 1:
                    damage = p.Slash();
                    e.setHP(e.HP - damage);
                    System.out.println("Pouzil jsi Slash.");
                    System.out.println("Nepritel zazazen.");
                    System.out.println("Udelane poskozeni: " + damage);
                    System.out.println();
                    break;
                case 2:
                    damage = p.Fireball();
                    e.setHP(e.HP - damage);
                    System.out.println("Pouzil jsi Fireball.");
                    System.out.println("Nepritel zazazen.");
                    System.out.println("Udelane poskozeni: " + damage);
                    System.out.println();
                    break;
                case 3:
                    damage = p.SneakyHit();
                    e.setHP(e.HP - damage);
                    System.out.println("Pouzil jsi Sneaky hit.");
                    System.out.println("Nepritel zazazen.");
                    System.out.println("Udelane poskozeni: " + damage);
                    System.out.println();
                    break;
                default:
                    System.out.println("Nevybral jsi utok, ztracis tah.");
            }
        }catch(InputMismatchException ex ){
            sc.nextLine();
            System.out.println("Stavas se tahu.");
        }
        return e.getHP();
    }

    /**
     * Method, which checks if Player has 0 HP
     * @param p = Player entity
     */

    public void HPCheck(Player p){
        if(p.getHP() == 0){
            p.setHP(p.getHP() - 1);
            System.out.println("Krvacis.");
        }
    }

    @Override
    public String toString() {
        return "Player{" +
                "HP=" + HP +
                ", strength=" + strength +
                ", intelligence=" + intelligence +
                ", luck=" + luck +
                '}';
    }
}
