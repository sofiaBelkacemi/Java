package game.actions;
import game.player.*;

import java.util.*;

import game.Ressources;

/**
 * Public class for Buy
 */
public abstract class Buy extends Actions {
    protected HashMap<Ressources, Integer> neededRessources;
    /**
     * Creates a new Buy action with a given name and the map of needed ressources to buy a specific ressource
     * @param name name of the action
     * @param description description of the action 
     */
    public Buy(String name, String description) {
        super(name,description);
        this.neededRessources = new HashMap<Ressources, Integer>();
       
    } 

    /**
     * add the bought ressource to the given  player's inventory and consume the needed resources
     * @param player the given player (the buyer) 
     * @param ressource the bought ressource 
     * @param coeff the amount of bought ressources
     */
    public void execute(Player player,Ressources ressource,int coeff){
        super.execute(player);
        player.addRessource(ressource, coeff);
        player.consumeRessources(this.neededRessources);
    } 
    
    /**
     * return true if the given player has the ressources needed to buy a specific ressource , false if not
     *@param player the given player ( the buyer) 
     *@return true idf the player can buy a specific ressource, false if not 
     */
    public  boolean canExecute(Player player) {
        
        boolean res = true;
    
    for (Ressources ressource : this.neededRessources.keySet()) {
        res = res && player.getRessources().containsKey(ressource) && player.getRessources().get(ressource) >= this.neededRessources.get(ressource);
    }

            return res; 

}

}


