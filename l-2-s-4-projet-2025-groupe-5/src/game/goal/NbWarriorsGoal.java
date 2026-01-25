package game.goal;

import java.util.Random;

import game.board.Board;
import game.player.Player;
import game.tile.Land;

/**
 * Public class for NbWarriorsGoal
 */
public class NbWarriorsGoal extends Goal{

    private int nbWarriors;

    /**
     * Creates a new goal with a board and initialize the number of warriors to reach
     * @param board the board
     */
    public NbWarriorsGoal(Board board) {
        super(board);
        Random ALEA = new Random();
        this.nbWarriors = 30 + ALEA.nextInt(5);
    }

    /**
     * return this goal's number of warriors to reach
     * @return this goal's number of warriors to reach
     */
    public int getNbWarriors(){
        return this.nbWarriors;
    }
    
    /**
     * return true if the player has put nbWarriors in his building
     * @param player the player who has this goal
     * @return true if the player has reach his goal, false else
     */
    public boolean isReached(Player player) {
        int playerWarriors = 0;
        for (Land land : player.getTiles()){
            playerWarriors += land.getBuilding().getDimension();
        }
        return playerWarriors >= this.nbWarriors;
    }

    
    public void printGoal(Player player) {
        System.out.println(player.getName()+ " your goal is to deploy "+this.nbWarriors+" warriors");

    }
    

}