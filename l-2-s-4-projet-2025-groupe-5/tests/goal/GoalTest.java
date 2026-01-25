package goal;

import game.goal.*;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import game.board.*;
import game.player.Player;
import game.tile.Land;

import game.building.*;



public class GoalTest {

 


@Test
public void IslandGoalTest(){
    Board board = new Board(2, 10, 10);
    IslandGoal islandGoal= new IslandGoal(board);
    Player player = new Player("Hogu","Ho ");
    assertFalse(islandGoal.isReached(player));
    
    ArrayList<Land> island = board.getIslands().get(0);
    for (Land land : island){
        player.gainNewTile(new Camp(0), land);
    }
    
    assertTrue(islandGoal.isReached(player));
    
} 

@Test
public void NbTilesGoalTest(){
    Board board = new Board(2, 10, 10);
    NbTilesGoal nbTilesGoal= new NbTilesGoal(board);
    Player player = new Player("Hogu","Ho ");

    assertFalse(nbTilesGoal.isReached(player));

    int cpt= nbTilesGoal.getNbTiles();
    
    for (List<Land> island : board.getIslands().values()){
        while (cpt>0){
            for (Land land : island){
                while (cpt>0){
        
                    player.gainNewTile(new Camp(0), land);
                    cpt--;
             }
            
            }
        } 
        }
    
    assertTrue(nbTilesGoal.isReached(player));
    
} 

@Test
public void NbWarriorsGoalTest(){
    Board board = new Board(2, 10, 10);
    NbWarriorsGoal nbWarriorsGoal= new NbWarriorsGoal(board);
    Player player = new Player("Hogu","Ho ");

    assertFalse(nbWarriorsGoal.isReached(player));
    
    Land l = board.getIslands().get(0).get(0);
    int nb= nbWarriorsGoal.getNbWarriors();
    player.gainNewTile(new Camp(nb), l);

    assertTrue(nbWarriorsGoal.isReached(player));
    
} 



}
