package game.actions;
import game.player.*;
import game.board.Board;
import game.tile.*;
import java.util.*;
import game.Ressources;

/**
 * Public class Destroy
 */
public class Destroy extends Build{

    /**
     * Creates a new Destroy action
     * @param board the given board
     * @param random a parameter that allows the computer to play , if set to true , coordinates given by the super.input() method are random .
     */
    public Destroy(Board board,boolean random) {
        super("Destroy","destroy one of your buildings",board,random,false);
    }

    /**
     * Destroys the building at given coordinates
     * @param player the player that destroys the building
     */
    public void execute(Player player) {
        // On récupère le couple des coordonnées
        super.execute(player);
        int[] couple = this.getCoordsDestroy(player);

        Iterator<Land> it = player.getTiles().iterator();
        boolean found = false;

        // On retire la tuile de la liste des tuiles possédées par le joueur et on retire le bâtiment
        while (!found) {
            Land tile = it.next();
            if (tile.getX() == couple[0] && tile.getY() == couple[1]) {
                for (Ressources res : tile.getBuilding().getRessourcesConstruction().keySet()) {
                    player.addRessource(res, tile.getBuilding().getRessourcesConstruction().get(res)/2);
                }
                found = true;
                // On retire la tuile de la liste
                player.removeTile(tile);
                // On retire le bâtiment de la tuile sur le plateau
                tile.setBuilding(null);
                tile.setPlayer(null);
            }
        }
    }

    /**
     * Checks if the player can destroy or not
     * @param player the player that wants to destroy
     * @return a boolean equal to true if the player has at least two tiles (he couldn't play eitherway because of getMap() method's implementation that would return null every time)
     */
    public boolean canExecute(Player player) {
        return player.getTiles().size() > 1;
    }
    
}
