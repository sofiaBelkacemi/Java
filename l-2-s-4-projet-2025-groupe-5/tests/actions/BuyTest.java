package actions;




import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;


import game.Ressources;
import game.actions.*;
import game.player.*;


public class BuyTest {

   @Test
   public void canExecuteIsCorrect(){
    
     Player player = new Player("hogu","ho ");
    Actions buythief1 =new BuyThief(1);
    Actions buythief2 =new BuyThief(0);
   


    assertFalse(buythief1.canExecute(player));
    assertFalse(buythief2.canExecute(player));

    player.addRessource(Ressources.WOOD, 2);
    player.addRessource(Ressources.WHEAT, 1);
    player.addRessource(Ressources.ORE, 1);

    assertTrue(buythief1.canExecute(player));
    assertFalse(buythief2.canExecute(player));

   } 
   
  @Test
  public void  executeisCorrect(){
    Player player = new Player("Solenn","So " );

    player.addRessource(Ressources.WOOD, 2);
    player.addRessource(Ressources.WHEAT, 1);
    player.addRessource(Ressources.ORE, 1);

    Actions buySecretWeapon =new BuySecretWeapon();
    Actions buythief1 =new BuyThief(1);


    assertFalse(player.getRessources().containsKey(Ressources.SECRET_WEAPON));
    buySecretWeapon.execute(player);
    assertTrue(player.getRessources().containsKey(Ressources.SECRET_WEAPON));
  
    assertEquals(0,player.getRessources().get(Ressources.ORE));
    assertEquals(1,player.getRessources().get(Ressources.WOOD));

    player.addRessource(Ressources.WHEAT, 1);
    player.addRessource(Ressources.ORE, 1);

    buythief1.execute(player); 

    assertEquals(2,player.getRessources().get(Ressources.SECRET_WEAPON));



  } 

}
