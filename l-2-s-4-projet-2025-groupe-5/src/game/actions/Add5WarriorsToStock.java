package game.actions;

import game.Ressources;
import game.player.Player;
import java.util.*;

/**
 * Public class for Add5WarriorsToStock
 */
public class Add5WarriorsToStock extends Buy{
    /**
     * Creates a new Add5WarriorsToStock action with a given name and the map of the needed ressources to buy 5 warriors
     * 
     */
    public Add5WarriorsToStock() {
        super("Add 5 Warriors To Stock","add 5 warriors to stock by consuming  [2 WHEAT ] [2 SHEEP ]  [1 ORE ]  " );
        this.neededRessources = new HashMap <Ressources, Integer>();
        this.neededRessources.put(Ressources.SHEEP,2);
        this.neededRessources.put(Ressources.ORE,1);
        this.neededRessources.put(Ressources.WHEAT,2);

        
    }

    /**
     * add the five warriors to the given  player's inventory and consume the needed resources
     * @param player a given player (the buyer) 
     */
    public void execute(Player player) {
        super.execute(player,Ressources.WARRIORS,5);

       
    }

    /**
     * return true if the given player has the ressources needed to buy 5 warriors , false if not
     *@param player the given player ( the buyer) 
     *@return true idf the player can buy 5 warriors, false if not 
     */
    public boolean canExecute(Player player) {
        return super.canExecute(player);
       
    }

}
