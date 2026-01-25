package game.actions;

import game.Ressources;

import game.player.Player;
/**
 * Public class for BuyThief
 */
public class BuyThief extends Buy {
    protected int nbThiefs;
    
    /**
     * Creates a new BuyThief action with a given name and the map of needed ressources to buy a thief and the number of possible thieves left  and the action that allows us to play the thief (to manages nb before and after playing the thief)
     *@param nbThiefs the numbers of available thieves 
          */
    public BuyThief(int nbThiefs) {
        super("buyThief","buy a thief (a secret weapon) by consuming [1 WOOD ] [1 ORE ] [1 WHEAT ]  ");
        this.neededRessources.put(Ressources.WOOD, 1);
        this.neededRessources.put(Ressources.ORE, 1);
        this.neededRessources.put(Ressources.WHEAT, 1);
        this.nbThiefs=nbThiefs;
    }

    /**
     * return the number of thieves available 
     * @return the number of thieves available
     */
    public int getNbThieves() {
        return this.nbThiefs;
    }

    /**
     * increments the number of thieves available 
     */
    public void regainThief() {
        this.nbThiefs++ ;
    }
    
    /**
     * add the bought thief to the given  player's inventory and consume the needed resources
     * @param player the given player (the buyer) 
     * 
     */
    public void execute(Player player){
        super.execute(player,Ressources.SECRET_WEAPON,1);
        this.nbThiefs-=1;
        System.out.println("A thief has been bought");
        player.printRessources();
        }
    /**
     * return true if the given player has the ressources needed to buy a thief , false if not
     *@param player the given player ( the buyer) 
     *@return true idf the player can buy a thief, false if not 
     */
    public boolean canExecute(Player player){
        return this.nbThiefs>0 && super.canExecute(player); 
    } 

}
    

