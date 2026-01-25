package game.goal;

import java.util.Random;

import game.board.Board;
import game.player.Player;

/**
 * Public class for ReachNbOfTiles
 */
public class NbTilesGoal extends Goal{
    private int nbTiles;
    
    /**
     * build a new goal ReachNbOFTiles with e given number of tiles and a given board
     * @param board the given board
     */
    public NbTilesGoal(Board board) {
        super(board);
        Random ALEA= new Random();
        this.nbTiles= 6+ ALEA.nextInt(4);
        
    }

    /**
     * return true if a given player has nbTiles tiles
     * @param player the given player
     * @return true if the given player reached the goal (has nbTiles tiles)
     */
    public boolean isReached(Player player) {
        return nbTiles<= player.getTiles().size();
    }

    
    public void printGoal(Player player) {
        System.out.println(player.getName()+ " your goal is to conquer "+this.nbTiles+" tiles");
    }

    /**
     * gets the number of conquered tiles required to reach the goal
     * @return the number of tiles
     */
    public int getNbTiles(){ 
        return this.nbTiles;
    }

}
