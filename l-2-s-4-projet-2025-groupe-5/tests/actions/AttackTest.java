package actions;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.*;
import java.util.*;

import org.junit.*;

import game.Ressources;
import game.actions.Attack;
import game.board.Board;
import game.player.Player;
import game.tile.*;
import game.building.*;

public class AttackTest {

    private static InputStream systemIn;
    private static PrintStream systemOut;
    private Attack attack ;
 
    private Player player;
    private Player player2;
    private Board board;
       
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
          this.board = new Board(2,10,15);
          this.attack = new Attack(board);
          this.player = new Player("Hugo","Hu ");
          this.player2 = new Player("toto","to ");
          this.board.forceToLand(0, 0);
          this.board.forceToLand(5, 6);
          this.player.gainNewTile(new Army(3), (Land) this.board.getBoard()[0][0]);
          this.player2.gainNewTile(new Army(2), (Land) this.board.getBoard()[5][6]);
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
     assertFalse(this.attack.canExecute(this.player));
     this.board.forceToLand(6, 6);
     this.player.gainNewTile(new Army(3), (Land) this.board.getBoard()[6][6]);
     assertTrue(this.attack.canExecute(this.player));
    }
 
    @Test
    public void secretWeaponUseTest(){
     this.player.addRessource(Ressources.SECRET_WEAPON, 1);
     this.simulateInput("1");
     assertEquals(1, this.attack.secretWeapon(player));
    }

    @Test
    public void secretWeaponNotUseTest(){
     this.player.addRessource(Ressources.SECRET_WEAPON, 1);
     this.simulateInput("0");
     assertEquals(0, this.attack.secretWeapon(player));
    }

    @Test
    public void secretWeaponNotPossibleTest(){
     assertEquals(0, this.attack.secretWeapon(player));
    }

    @Test
    public void tileChooseTest(){
      Map <Integer,Land> l = new HashMap<Integer,Land>();
      Land land = (Land)this.board.getBoard()[0][0];
      l.put(1,land);
      this.simulateInput("1");
      assertEquals(land, this.attack.tileChoose(l));
    }
    
}
