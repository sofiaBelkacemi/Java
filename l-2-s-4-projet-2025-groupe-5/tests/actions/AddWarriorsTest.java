package actions;
import static org.junit.Assert.*;

import java.io.*;

import org.junit.*;

import game.Ressources;
import game.actions.AddWarriors;
import game.building.*;
import game.player.Player;
import game.tile.Land;
import game.tile.LandType;

public class AddWarriorsTest {


   private static InputStream systemIn;
   private static PrintStream systemOut;
   private AddWarriors addWarriors ;

  
   private Player player;
   private Army army;
   private Land land;
   
   @BeforeClass // sauvegarde de System.in et Syetm.out
   public static void changeSystemOut() {
      System.out.println("tests begin");
      systemIn = System.in;
      systemOut = System.out;
      System.setOut(new PrintStream(new ByteArrayOutputStream()));   // détourne System.out
      System.out.println("NE SERA PAS VISIBLE SUR LA SORTIE STANDARD");
   }
   @AfterClass // restauration de System.in et Syetm.out
   public static void restoreSystemInOut() throws IOException {
      System.setIn(systemIn);
      System.setOut(systemOut);
      System.out.println("tests end");
   }
   
   @Before 
   public void init() {
      this.addWarriors = new AddWarriors(false);
      this.player = new Player("Hugo","Hu ");
      this.land = new Land(LandType.FIELD, 0, 0, 0);
      this.army = new Army(2) ;
   }

   /** permet de simuler une saisie au clavier en fournissant la chaine qui serait saisie
    * @param input la chaine saisie, qui sera donc récupérée par un scanner qui lirait sur Scanner.in  
    */
    public void simulateInput(String input) {   
      InputStream in = new ByteArrayInputStream(input.getBytes()); 
      System.setIn(in);  // détourne System.in vers in
   }

   @Test
   public void canExecuteTest(){
      assertFalse(addWarriors.canExecute(this.player));
      
      this.player.gainNewTile(army ,land);
      this.player.addRessource(Ressources.WARRIORS, 5);
      assertTrue(addWarriors.canExecute(this.player));

   }
   @Test
   public void executeTest() {
      
      this.player.gainNewTile(army ,land);
      this.player.addRessource(Ressources.WARRIORS, 5);
      this.simulateInput("0"); 
      this.addWarriors.execute(this.player);
      Army a=(Army) this.player.getTiles().get(0).getBuilding();
      assertEquals(3, a.getDimension());
   }


}
