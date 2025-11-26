import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

/**
 * Class, where the game is build
 */

public class Console {

    private ArrayList<Enemy> enemies;
    private Player player;

    public Console() {
        ArrayList<Enemy> enemies = new ArrayList<>();
        Player player = new Player();
    }

    /**
     * Method, where the game works
     */

    public void PLay() throws Exception {
        Random rd = new Random();
        Scanner sc= new Scanner(System.in);
        int enemiesDown = 0;
        int firstTurnActivated = 0;
        Player p = new Player(15, 1, 1, 1);
        this.enemies = new ArrayList<>();
        enemies.add(new AgresiveEnemy(0, 0, 0, true));
        enemies.get(0).setHP(rd.nextInt(5, 16));
        enemies.get(0).setStrength(rd.nextInt(1, 4));
        enemies.get(0).setIntelligence(rd.nextInt(1, 4));
        enemies.add(new PassiveEnemy(0, 0, 0, false));
        enemies.get(1).setHP(rd.nextInt(5, 11));
        enemies.get(1).setStrength(rd.nextInt(1, 4));
        enemies.get(1).setIntelligence(rd.nextInt(1, 4));
        Enemy getEnemy = enemies.get(rd.nextInt(0, 2));
        while (p.getHP() > 0 && enemiesDown != 2) {
            System.out.println();
            System.out.println("Bojujes proti: " + getEnemy.getType());
           if (getEnemy.isFirstTurn() == true && firstTurnActivated != 1) {
                System.out.println("Nepritel je prvni na  tahu.");
                p.getHitted(p, getEnemy);
               System.out.println("Zbyva ti tolik Hp: " + p.getHP());
               p.HPCheck(p);
               firstTurnActivated++;
               System.out.println();
            }
            System.out.println("Jsi na tahu.");
            System.out.println("Co udelas?");
            System.out.println("1) Utok   2) Heal:");

            try{
                int action = sc.nextInt();
                switch (action) {
                    case 1:
                        p.Attack(p, getEnemy);
                        break;
                    case 2:
                        p.Heal(p);
                        break;
                    default: System.out.println("Nevybral si zadnou akci, tah ztracis.");
                }
            }catch (InputMismatchException e){
                sc.nextLine();
               System.out.println("Stavas se tahu.");
            }

            if (getEnemy.getHP() <= 0) {
                System.out.println("Porazil si nepritele.");
                p.Heal(p);
               p.AttributesUpgrade(p);
                enemiesDown++;
                firstTurnActivated--;

                if(getEnemy.getType() == "Aggressive"){
                    getEnemy = enemies.get(1);
                }else{
                    getEnemy = enemies.get(0);
                }

                try(BufferedReader rdC = new BufferedReader(new FileReader("Cutscene.txt"))){
                    String textC = "" ;
                    while((textC = rdC.readLine()) != null){
                        System.out.println(textC);
                    }

                    System.out.println();

                }catch(FileNotFoundException e){
                    System.out.println("Soubor nebyl nalezen.");
                }catch(IOException e){
                    System.out.println("Chyba se souborem.");
                }

            } else {
                System.out.println();
                System.out.println("Nepritel je na tahu.");
                p.getHitted(p , getEnemy);
                System.out.println("Zbyva ti tolik Hp: " + p.getHP());
                p.HPCheck(p);
                System.out.println();
            }
        }

        System.out.println();
        System.out.println();

        if (p.getHP() <= 0) {
           try(BufferedReader rdA = new BufferedReader(new FileReader("EpilogueA.txt"))){
               String textA = "" ;
                while((textA = rdA.readLine()) != null){
                    System.out.println(textA);
               }

                System.out.println();

           }catch(FileNotFoundException e){
               System.out.println("Soubor nebyl nalezen.");
           }catch(IOException e){
               System.out.println("Chyba se souborem.");
           }

        }
        if (enemiesDown == 2) {
            try(BufferedReader rdB = new BufferedReader(new FileReader("EpilogueB.txt"))){
                String textB = "";
                while((textB = rdB.readLine()) != null){
                    System.out.println(textB);
                }

                System.out.println();

            }catch(FileNotFoundException e){
                System.out.println("Soubor nebyl nalezen.");
            }catch (IOException e){
                System.out.println("Chyba se souborem.");
            }
        }
    }

    /**
     * Method, which gives player option to play again within system
     */

    public void playAgain() throws Exception{
        Scanner sc = new Scanner(System.in);
        int systemOff = 0;
        while(systemOff != 1){
            System.out.println("Checes hrat znovu?");
            System.out.println("1) Ano  2) Ne");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Restartuju hru");
                    PLay();
                    break;
                case 2:
                    System.out.println("Vypinam system.");
                    systemOff++;
                    break;
               default: systemOff++;
            }
        }
    }

    /**
     *Method, which reads Prologue.txt
     */

    public void prologueRead(){
        try(BufferedReader rdP = new BufferedReader(new FileReader("Prologue.txt"))){
            String textP = "";
            while((textP = rdP.readLine()) != null){
                System.out.println(textP);
            }

        }catch(FileNotFoundException e){
           System.out.println("Souber nebyl nalezen.");
        }catch(IOException e){
            System.out.println("Chyba se souborem.");
        }
    }

    @Override
    public String toString() {
        return "Console{" +
                "enemies=" + enemies +
                ", player=" + player +
                '}';
    }
}
