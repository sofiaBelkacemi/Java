package game.actions;
import java.util.*;

import game.Ressources;
import game.io.Input;
import game.player.Player;

/**
 * public class for PlayThief
 */
public class PlayThief extends Actions {
    protected ArrayList<Player> players;
    protected BuyThief buyThief ;

    /**
     * creates a new action PlayThief with the list of players , the number of playable thieves and the action that allows us to buy thieves
     * @param players the players 
     * @param buyThief the action buythief that goes with this action 
     */
    public PlayThief(ArrayList<Player> players,Actions buyThief){
        super("PlayThief", "play the thief and steal the totality of a ressource from all the players , consuming [1 SECRET_WEAPON ] ");
        this.players=players;
        this.buyThief=(BuyThief) buyThief;
    
    }

    /**
     * steals a ressorces of the choice of a given player from all the other players
     *@param player the given player 
     */
    public void execute(Player player) {
        if (this.canExecute(player)){
            ArrayList<Ressources> ressourcesPossible =Ressources.getRessourceExchangeable();
            System.out.println("what ressource do you want to steal ?");
            this.printOptions(ressourcesPossible);
        
        try {
            int choice = Input.readInt();
            Ressources ressourceVolee= ressourcesPossible.get(choice);
            int quantite=0;
            for(Player victime : this.players){
                 quantite+=victime.getRessources().get(ressourceVolee);
                victime.getRessources().put(ressourceVolee,0);
            
            }
            player.getRessources().put(ressourceVolee,quantite);
            player.getRessources().remove(Ressources.SECRET_WEAPON);
            this.buyThief.regainThief();
            
            
        } 
        catch (Exception e) {
            System.out.println("It's impossible to steal  ");
        }
        
    }
}  
    /**
     * prints the ressources that the player can steal
     * @param l the list of ressources 
     */
    private void printOptions(List<Ressources> l){
        for (int i = 0; i < l.size(); i++){
            System.out.println(i + " : " + l.get(i));
        }
    }
    /** says if a given player can steal a ressorce from the other players
     *@param player the given player
     *@return true if the player has at least one secret weapon 
     */
    public boolean canExecute(Player player){
        return player.hasSecretWeapon();
    } 



    
}