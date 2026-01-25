import game.tile.*;
import game.building.*;
import game.player.Player;
import game.Ressources;


import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    private Player player1;
    private Land aLand1 ;
    private Land aLand2;
    
    private Building aBuilding ;
    private Building anotherBuilding ;

    @BeforeEach
    public void before(){
        this.player1 = new Player("hugo","hu ");
        this.aLand1=new Land(LandType.FIELD, 1,1,1);
        this.aLand2=new Land(LandType.MEADOW, 1,1,2);
        

        this.aBuilding=new Army(0); 
        this.anotherBuilding=new Harbor();
        


    }

    @Test
    public void gainNewTileTest(){

        assertTrue(this.player1.getTiles().isEmpty());

        this.player1.gainNewTile(aBuilding,aLand1);

        assertTrue(this.player1.getTiles().contains(aLand1));
    }
    
    @Test
    public void removeTileTest(){

        assertTrue(this.player1.getTiles().isEmpty());

        this.player1.gainNewTile(aBuilding,aLand1);

        assertTrue(this.player1.getTiles().contains(aLand1));

        this.player1.removeTile(aLand1);

        assertFalse(this.player1.getTiles().contains(aLand1));
    }

   @Test 
   public void addRessourceTest(){
    for (Ressources ressources : this.player1.getRessources().keySet()){
        assertTrue(this.player1.getRessources().get(ressources) == 0);
    }
    this.player1.addRessource(Ressources.WHEAT, aBuilding.getCoef());
    assertTrue(this.player1.getRessources().containsKey(Ressources.WHEAT));


   } 

  @Test
  public void harvesttest(){
    for (Ressources ressources : this.player1.getRessources().keySet()){
        assertTrue(this.player1.getRessources().get(ressources) == 0);
    }

    this.player1.gainNewTile(aBuilding,aLand1);
    this.player1.gainNewTile(aBuilding,aLand2);

    this.player1.harvest();

    assertTrue(this.player1.getRessources().containsKey(Ressources.WHEAT));
    assertTrue(this.player1.getRessources().containsKey(Ressources.SHEEP));

    assertEquals(1, this.player1.getRessources().get(Ressources.WHEAT));
    assertEquals(1, this.player1.getRessources().get(Ressources.SHEEP));


  }  

 @Test
 public void hasHarborTest(){
    assertTrue(this.player1.getTiles().isEmpty());

    this.player1.gainNewTile(aBuilding,aLand1);

    assertFalse(this.player1.hasHarbor());

    this.player1.gainNewTile(anotherBuilding,aLand2);

    assertTrue(this.player1.hasHarbor());


 }   

 @Test
 public void nbPointsTest(){

     
     assertEquals(0,this.player1.nbPoints());

     this.player1.gainNewTile(new Farm(),aLand1);
     this.player1.gainNewTile(new Harbor(),aLand2);
     assertEquals(1,this.player1.nbPoints());

     Land aLand3=new Land(LandType.MEADOW, 2,3,3);
     this.player1.gainNewTile(new Farm(),aLand3);
     assertEquals(3,this.player1.nbPoints());

     Land aLand4=new Land(LandType.MEADOW, 3,4,4);
    this.player1.gainNewTile(new Exploitation(),aLand4);
     assertEquals(6,this.player1.nbPoints());;
 }
 

}
    
