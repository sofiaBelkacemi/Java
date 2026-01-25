package game.actions;

import java.util.HashMap;

import game.Ressources;

import game.player.Player;
/*
 * Public class for BuySecretWeapon
 */
public class BuySecretWeapon extends Buy {
   
    /**
     * Creates a new BuySecretWeapon action with a given name and the map of the needed ressources to buy a secret weapon
     * 
     */
    public BuySecretWeapon() {
        super("BuySecretWeapon", "buy a secret weapon by consuming [1 WOOD ] [1 ORE ] ");
        this.neededRessources = new HashMap <Ressources, Integer>();
        this.neededRessources.put(Ressources.WOOD,1);
        this.neededRessources.put(Ressources.ORE,1);
        
    }
    
    /**
     * add the bought secret weapon to the given  player's inventory and consume the needed resources
     *@param player a given player (the buyer) 
     */
    public void execute(Player player) {
        super.execute(player,Ressources.SECRET_WEAPON,1);
       
    }

    /**
     * return true if the given player has the ressources needed to buy a secret weapon , false if not
     *@param player the given player ( the buyer) 
     *@return true idf the player can buy a secret weapon, false if not 
     */
    public boolean canExecute(Player player){

        return super.canExecute(player);
    }

}
