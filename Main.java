
public class Main {
    public static void main(String[] args)  {

        Console c = new Console();

          c.prologueRead();

          try{
              c.PLay();
              c.playAgain();
          }catch (Exception e){
              System.out.println("Spatne tlacitko, system se vypina.");
          }
    }
}