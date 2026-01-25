package game.actions;

import java.util.HashMap;

import game.Ressources;
import game.board.Board;
import game.building.*;
import game.player.Player;
import game.tile.Land;

/**
 * Public class for UpgradeFarm
 */
public class UpgradeFarm extends Build {

    /**
     * Creates a new UpgradeFarm object
     * @param board the board
     * @param random a parameter that allows the computer to play , if set to true , coordinates given by the super.input() method are random .

     */
    public UpgradeFarm(Board board,boolean random) {
        super("UpgradeFarm","upgrade a farm to an exploitation by consuming [2 WOOD ] [1 SHEEP ] [1 WHEAT ]   ",board,random,false);
    }

    /**
     * Upgrades a farm at the given coordinates into an exploitation
     * @param player the player that executes
     */
    public void execute(Player player) {
        super.execute(player);
        int[] couple = getCoordsUpgrade(player,"farm");
        Land tile = (Land) this.getBoard().getBoard()[couple[0]][couple[1]];
        Building ex = new Exploitation();
        tile.setBuilding(ex);

        System.out.println("Tile chosen : " + tile.getType() + " [ Line : " + couple[0] + " | Column : " + couple[1] + " ]\n");

        Building farm = new Farm();
        player.consumeRessources(farm.getRessourcesUpgrade());
        player.printRessources();
    }

    /**
     * Checks if the player can upgrade a farm
     * @param player the player to check
     * @return a boolean equal to true if the player can upgrade a farm
     */
    public boolean canExecute(Player player){
        boolean hasFarm = false;

        for (Land tile : player.getTiles()) {
            hasFarm = hasFarm || (tile.getBuilding() instanceof Farm);
        }

        Farm farm = new Farm();
        HashMap<Ressources,Integer> ressourcesU = farm.getRessourcesUpgrade();
        return hasFarm && super.canExecute(player, ressourcesU,true);
    }

}
