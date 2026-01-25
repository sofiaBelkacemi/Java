package game;

import java.util.*;

import game.actions.*;
import game.building.Building;
import game.building.Army;
import game.player.Player;
import game.goal.*;
 
/**
 * Public class for AresrGame
 */
public class AresGame extends Game{

    private Map<Player,Goal> goalList;

    /**
     * creates a new AresGame with a board built with a given length and width, a number of players, a number of thieves and a list of actions
     * @param nbPlayer the given number of players
     * @param length the given length of the board 
     * @param width the given width of the board 
     */
    public AresGame(int nbPlayer, int length, int width) {
        super(nbPlayer, length, width);
        
        this.actions.put(-1, new BuildArmy(board, false, true));
        this.actions.put(5,new BuildArmy(this.board, false, false));
        this.actions.put(6,new BuySecretWeapon());
  
        this.actions.put(7,new UpgradeArmy(this.board, false));

        this.actions.put(8,new Attack(this.board));
        this.actions.put(9,new Add5WarriorsToStock());
        this.actions.put(10,new AddWarriors(false));

        this.goalList =new HashMap<Player,Goal>();
        this.assignGoals();

        
    }

    /**
      * create the game's list of players with a name and 30 warriors for each player , the players can't have the same name
      * @param nbPlayer the given number of players 
      */
    public void addPlayers(int nbPlayer){
        super.addPlayers(nbPlayer);

        // ajout des 30 guerriers à chaque joueurs 
        for (int i=0;i<this.players.size();i+=1){
            this.players.get(i).addRessource(Ressources.WARRIORS, 30);
            

        } 
    } 

    /**
     * assigns a random goal to each player
     */
    public void assignGoals(){
        Map<Integer,Goal> goals= new HashMap<Integer,Goal>();
        goals.put(0,new IslandGoal(this.board));
        Random ALEA = new Random();
        for (Player player : this.players) {
            goals.put(1,new NbTilesGoal(this.board));
            goals.put(2,new NbWarriorsGoal(this.board));
            Goal g= goals.get(ALEA.nextInt(3));
            this.goalList.put(player,g);
        } 
    } 

    /**
     * returns true if a given player has won
     * @param player the given player 
     * @return true if the given player has won
     */
    public  Boolean winner(Player player){
        Goal g=this.goalList.get(player);
        
        return g.isReached(player) ;
    
    } 
    /**
     * removes a given player from the list of players
     * @param player the given player
     */
    public void removePlayer(Player player){
        this.players.remove(player);
    } 

    /**
     * displays the goals of each player
     */
    public void displayGoals(){
        for (Player player : this.goalList.keySet()) {
            Goal g=this.goalList.get(player);
            g.printGoal(player);
        }
    } 

    /**
     * allows the each player to build 2 armies on the board , this will count as the 2 first rounds 
     */
    public void GameStarter(){
        
        Building army = new Army(1);
        HashMap<Ressources,Integer> ressourcesC = army.getRessourcesConstruction();
        super.GameStarter(-1,ressourcesC);
    } 


}
