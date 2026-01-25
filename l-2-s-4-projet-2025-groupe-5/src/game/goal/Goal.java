package game.goal;

import game.board.Board;
import game.player.Player;

/**
 * Public class for Goal
 */
public abstract class Goal {

    protected Board board;
    
    /**
     * build a goal with a given board
     * @param board the given board
     */
    public Goal(Board board){
        
        this.board = board;
    }

    /**
     * return true if the goal is reached by a given player 
     * @param player the given player
     * @return true if the given player reached the goal 
     */
    public abstract boolean isReached(Player player);

    /**
     * prints the goal of a given player
     *@param player the given player 
     */
    public  abstract void printGoal(Player player);
}
