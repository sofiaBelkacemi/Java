package game.actions;

import java.util.HashMap;

import game.Ressources;
import game.board.Board;
import game.building.*;
import game.player.Player;
import game.tile.Land;

/**
 * Public class for UpgradeArmy
 */
public class UpgradeArmy extends Build {

    /**
     * Creates a new UpgradeArmy object
     * @param board given board
     * @param random a parameter that allows the computer to play , if set to true , coordinates given by the super.input() method are random .

     */
    public UpgradeArmy(Board board,boolean random) {
        super("UpgradeArmy","upgrad an army to a camp by consuming [2 WOOD ] [3 ORE ]  ",board,random,false);
    }

    /**
     * Upgrades the army at given coordinates (couple) into a camp
     * @param player the player that upgrades
     */
    public void execute(Player player) {
        super.execute(player);
        int[] couple = getCoordsUpgrade(player,"army");
        Land tile = (Land) this.getBoard().getBoard()[couple[0]][couple[1]];
        // On crée un nouvel objet camp avec autant de soldats qu'il y en avait sur l'objet army de la tuile récupérée
        Building camp = new Camp(tile.getBuilding().getDimension());
        tile.setBuilding(camp);

        System.out.println("Tile chosen : " + tile.getType() + " [ Line : " + couple[0] + " | Column : " + couple[1] + " ]\n");

        Building army = new Army(0);
        player.consumeRessources(army.getRessourcesUpgrade());
        player.printRessources();
    }

    /**
     * Checks if the player can upgrade an army
     * @param player the player to check
     * @return a boolean equal to true if the player can upgrade
     */
    public boolean canExecute(Player player){
        boolean hasArmy = false;

        for (Land tile : player.getTiles()) {
            hasArmy = hasArmy || (tile.getBuilding() instanceof Army);
        }

        Army army = new Army(0);
        HashMap<Ressources,Integer> ressourcesU = army.getRessourcesUpgrade();
        return hasArmy && super.canExecute(player, ressourcesU,true);
    }

}
