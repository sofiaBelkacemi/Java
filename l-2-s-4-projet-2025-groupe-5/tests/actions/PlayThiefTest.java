package actions;
import static org.junit.jupiter.api.Assertions.*;
import java.io.*;

import org.junit.*;



import game.Ressources;
import game.player.Player;

import game.actions.BuyThief;
import game.actions.PlayThief;

import java.util.*;

public class PlayThiefTest {
    private static InputStream systemIn;
    private static PrintStream systemOut;
    private BuyThief buyThief ;
    private PlayThief playThief;

   private Player player1;
   private Player player2;
   private Player player3;
   private ArrayList<Player> players;

   
   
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
      this.buyThief = new BuyThief(1);
      this.player1 = new Player("Hugo","Hu ");
      this.player2 = new Player("victime1","vi ");
      this.player3 = new Player("victime2","vi1S");
      this.players= new ArrayList<Player>();
      this.players.add(this.player1 );
      this.players.add(this.player2 );
      this.players.add(this.player3);
      this.playThief = new PlayThief(this.players,this.buyThief);
      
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
      assertFalse(this.playThief.canExecute(this.player1));
     this.player1.addRessource(Ressources.SECRET_WEAPON, 1);
     assertTrue(playThief.canExecute(this.player1));

   }
   @Test
   public void executeTest() {
      assertEquals(0, player1.getRessources().get(Ressources.SHEEP));
      this.player1.addRessource(Ressources.SECRET_WEAPON, 1);
      this.player2.addRessource(Ressources.SHEEP, 5);
      this.player3.addRessource(Ressources.SHEEP, 5);
      this.simulateInput("3"); 
      this.playThief.execute(this.player1);
      assertEquals(10, player1.getRessources().get(Ressources.SHEEP));
      assertEquals(0, player2.getRessources().get(Ressources.SHEEP));
      assertEquals(0, player3.getRessources().get(Ressources.SHEEP));
      assertEquals(2, buyThief.getNbThieves());
      
   }


}



