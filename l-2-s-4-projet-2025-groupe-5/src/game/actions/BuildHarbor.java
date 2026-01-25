package game.actions;
import java.util.HashMap;

import game.board.Board;
import game.building.*;
import game.player.Player;
import game.Ressources;
import game.tile.Land;

/**
 * Public class for BuildHarbor
 */
public class BuildHarbor extends Build {

    /**
     * Creates a new BuildHarbor action
     * @param board the given board
     * @param random a parameter that allows the computer to play , if set to true , coordinates given by the super.input() method are random .
     * @param global allows the player to place anywhere on the map , even if they don't own an harbor
     */
    public BuildHarbor(Board board,boolean random,boolean global) {
        super("BuildHarbor","build an harbor by consuming [1 WOOD ] [2 SHEEP ] ",board,random,global);
    }

    /**
     * Gets the coordinates then builds a new harbor
     * @param player the player that builds
     */
    public void execute(Player player) {
        super.execute(player);
        // On récupère le couple des coordonnées
        int[] couple = this.getCoordsBuild(player,true,"harbor");
        
        Building harbor = new Harbor();
        Land tile = (Land) this.getBoard().getBoard()[couple[0]][couple[1]];
        player.gainNewTile(harbor, tile);

        System.out.println("Tile chosen : " + tile.getType() + " [ Line : " + couple[0] + " | Column : " + couple[1] + " ]\n");

        player.consumeRessources(harbor.getRessourcesConstruction());
        player.printRessources();
    }

    /**
     * Checks if the player can build or not
     * @param player player to check
     * @return a boolean equals to true if the player can build an harbor
     */
    public boolean canExecute(Player player){
        Harbor temp = new Harbor();
        HashMap<Ressources,Integer> ressourcesC = temp.getRessourcesConstruction();
        return super.canExecute(player, ressourcesC,false);
    }

}
