package game.goal;

import java.util.*;

import game.board.Board;
import game.player.Player;
import game.tile.*;

/**
 * Public class for IslandGoal
 */
public class IslandGoal extends Goal{

    /**
     * Creates a new goal with a board
     * @param board the board
     */
    public IslandGoal(Board board) {
        super(board);
    }

    /**
     * return true if the player has conquered an island
     * @param player the player who has this goal
     * @return true if the player has reach his goal, false else
     */
    public boolean isReached(Player player) {
        for (List<Land> island : this.board.getIslands().values()){
            boolean res = true;
            for (Land land : island){
                res = res && player.getTiles().contains(land);
            }
            if (res){
                return res;
            }
        }
        return false;
    }

    
    public void printGoal(Player player) {
       System.out.println(player.getName()+ " your goal is to conquer an entire island");
    }

}
