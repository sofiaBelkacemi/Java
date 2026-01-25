package actions;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.*;
import org.junit.*;

import game.Ressources;
import game.actions.ExchangeWithHarbor;
import game.player.Player;
import game.tile.*;
import game.building.*;

public class ExchangeWithHarborTest {

    private static InputStream systemIn;
   private static PrintStream systemOut;
   private ExchangeWithHarbor exchange ;

   private Player player;
   private Land land;
   private Harbor harbor;
      
      @BeforeClass 
      public static void changeSystemOut() {
         System.out.println("tests begin");
         systemIn = System.in;
         systemOut = System.out;
         System.setOut(new PrintStream(new ByteArrayOutputStream()));   
      }
      @AfterClass
      public static void restoreSystemInOut() throws IOException {
         System.setIn(systemIn);
         System.setOut(systemOut);
         System.out.println("tests end");
      }
      
      @Before 
      public void init() {
         this.exchange = new ExchangeWithHarbor(false);
         this.player = new Player("Hugo","Hu ");
         this.land = new Land(LandType.FIELD, 0, 0, 0);
         this.harbor = new Harbor();
         this.player.gainNewTile(harbor, this.land);
   }

   /** permet de simuler une saisie au clavier en fournissant la chaine qui serait saisie
    * @param input la chaine saisie, qui sera donc récupérée par un scanner qui lirait sur Scanner.in  
    */
    public void simulateInput(String input) {   
      InputStream in = new ByteArrayInputStream(input.getBytes()); 
      System.setIn(in);  
   }

   @Test
   public void canExecuteTest(){
    assertFalse(exchange.canExecute(this.player));
    this.player.addRessource(Ressources.SHEEP, 3);
    assertTrue(exchange.canExecute(this.player));
    Player player2 = new Player("Toto","To S");
    player2.addRessource(Ressources.WHEAT, 2);
    assertFalse(exchange.canExecute(player2));
   }

   @Test
   public void ressourceLostTest(){
    this.player.addRessource(Ressources.SHEEP, 3);
    assertEquals(3, this.player.getRessources().get(Ressources.SHEEP));
    this.simulateInput("0"); 
    this.exchange.ressourceLost(this.player);
    assertEquals(1, this.player.getRessources().get(Ressources.SHEEP));
   }

   @Test
   public void ressourceGainedTest(){
    this.player.addRessource(Ressources.SHEEP, 3);
    assertEquals(0, this.player.getRessources().get(Ressources.WOOD));
    this.simulateInput("0"); 
    this.exchange.ressourceGained(this.player);
    assertEquals(1, this.player.getRessources().get(Ressources.WOOD));
   }
}
