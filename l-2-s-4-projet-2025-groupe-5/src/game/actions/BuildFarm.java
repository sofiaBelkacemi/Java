package game.actions;
import java.util.*;

import game.board.*;
import game.building.*;
import game.player.*;
import game.Ressources;
import game.tile.*;

/**
 * Public class for BuildFarm
 */
public class BuildFarm extends Build {
    /**
     * Creates a new BuildFarm action
     * @param board the given board
     * @param random a parameter that allows the computer to play , if set to true , coordinates given by the super.input() method are random .
     * @param global allows the player to place anywhere on the map , even if they don't own an harbor

     */
    public BuildFarm(Board board,boolean random,boolean global) {
        super("BuildFarm","build a farm by consuming [1 WOOD ] [1 ORE ] " ,board,random,global);
    }

    /**
     * Gets the coordinates then builds a new farm
     * @param player the player that builds
     */
    public void execute(Player player) {
        super.execute(player);
        // On récupère le couple des coordonnées
        int[] couple = this.getCoordsBuild(player,false,"farm");

        Building farm = new Farm();
        Land tile = (Land) this.getBoard().getBoard()[couple[0]][couple[1]];
        player.gainNewTile(farm, tile);

        System.out.println("Tile chosen : " + tile.getType() + " [ Line : " + couple[0] + " | Column : " + couple[1] + " ]\n");

        player.consumeRessources(farm.getRessourcesConstruction());
        player.printRessources();
        
    }

    /**
     * Checks if the player can build or not
     * @param player player to check
     * @return a boolean equals to true if the player can build a farm
     */
    public boolean canExecute(Player player){
        Farm temp = new Farm();
        HashMap<Ressources,Integer> ressourcesC = temp.getRessourcesConstruction();
        return super.canExecute(player, ressourcesC,false);
    }
}
