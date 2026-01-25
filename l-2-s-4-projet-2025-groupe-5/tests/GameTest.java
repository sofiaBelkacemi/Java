
import game.DemeterGame;
import game.Ressources;


import org.junit.AfterClass;

import org.junit.BeforeClass;
import org.junit.jupiter.api.*;
import java.io.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;


import game.player.Player;
import game.tile.Land;
import game.tile.LandType;
import game.building.*;



public class GameTest {
    private static InputStream systemIn;
    private static PrintStream systemOut;
    private DemeterGame game;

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

    /** permet de simuler une saisie au clavier en fournissant la chaine qui serait saisie
    * @param input la chaine saisie, qui sera donc récupérée par un scanner qui lirait sur Scanner.in  
    */
    public void simulateInput(String input) {   
        InputStream in = new ByteArrayInputStream(input.getBytes()); 
        System.setIn(in);  // détourne System.in vers in
    }
    

    @Test
    public void execuableActionsTest(){
        this.simulateInput("Hogu"); 
        this.game = new DemeterGame(1,10,10,2);
        Player player=game.getPlayers().get(0);
        ArrayList<Integer> liste =this.game.executableActions(player);

        assertTrue(liste.isEmpty());

        player.addRessource(Ressources.ORE,3);
        liste =game.executableActions(player);

        assertTrue(liste.contains(3));
    } 

   @Test
   public void winnerTest(){
    this.simulateInput("Hogu"); 
    this.game = new DemeterGame(1,10,10,2);
    Player player=game.getPlayers().get(0);

    assertFalse(this.game.winner(player));
    Land land =new Land(LandType.FIELD,0,0 ,7);
    
    
    for(int i=0;i<7;i+=1){
        player.gainNewTile(new Exploitation(), land);
    } 

    assertTrue(this.game.winner(player));
   }  


}
