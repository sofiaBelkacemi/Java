package game;

import java.util.*;

import game.actions.*;
import game.building.Building;
import game.building.Farm;
import game.player.Player;


/**
 * Public class for DemeterGame
 */
public class DemeterGame  extends Game{



    /**
     * creates a new demeterGame with a board built with a given length and width, a number of players, a number of thieves and a list of actions
     * @param nbPlayer the given number of players
     * @param length the given length of the board 
     * @param width the given width of the board 
     * @param nbThieves the given number of thieves
     */
    public DemeterGame(int nbPlayer,int length,int width,int nbThieves){
        super(nbPlayer,length,width); 

   
        this.actions.put(-1, new BuildFarm(board, false, true));
        this.actions.put(5,new BuildFarm(this.board, false, false));
        this.actions.put(6,new BuyThief(nbThieves));
  
        this.actions.put(7,new UpgradeFarm(this.board, false));

        this.actions.put(8,new PlayThief(players, this.actions.get(6)));
    }

    
    
    


    /**
     * allows the each player to build 2 farms on the board , this will count as the 2 first rounds 
     */
    public void GameStarter(){
        Building farm = new Farm();
        HashMap<Ressources,Integer> ressourcesC = farm.getRessourcesConstruction();
        super.GameStarter(-1,ressourcesC);
    } 


   

    /**
     * returns true if a given player has won
     * @param player the given player 
     * @return true if the given player has won
     */
    public  Boolean winner(Player player){
        
        return player.nbPoints()>=12 ;
    
    } 

    /**
     * allows a given player to rxecute a given action
     * @param action the index of the action that will be executed by the player 
     * @param player the given player 
     */
    public void execute(int action, Player player){
        super.execute(action, player);
        if(action==8){
            for(Player aPlayer : this.players){
                System.out.println();
                aPlayer.printRessources();
               

            } 
        } 
    } 
}