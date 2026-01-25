package game;

import java.util.*;
import game.io.Input;


import game.actions.*;
import game.board.*;

import game.player.Player;
import game.tile.Land;


/**
 * Public class for Game
 */
public abstract class Game {

    protected ArrayList<Player> players ;
    protected Map<Integer,Actions> actions;
    protected Board board ;

    /**
     * creates a new Game with a board built with a given length and width, a number of players, a number of thieves and a list of actions
     * @param nbPlayer the given number of players
     * @param length the given length of the board 
     * @param width the given width of the board 
    
     */
    public Game(int nbPlayer,int length,int width){
        this.board= new Board(nbPlayer,length,width) ;

        this.actions = new HashMap<Integer,Actions>();
 
        this.actions.put(1,new BuildHarbor(this.board, false, false));

        this.actions.put(2,new Destroy(this.board, false));
        this.actions.put(3,new ExchangeRessource(false));
        this.actions.put(4,new ExchangeWithHarbor(false));
         
        this.players=new ArrayList<Player>();
        this.addPlayers(nbPlayer);
        
    }

     /**
      * create the game's list of players with a name for each player , the players can't have the same name
      * @param nbPlayer the given number of players 
      */
    public void addPlayers(int nbPlayer) {
        ArrayList<String> names=new ArrayList<String>();
        String name="";
        for(int i=0;i<nbPlayer;i+=1){
            System.out.println( "## player n°"+(i+1)+",how do you want to call yourself ?");
            name= Input.readString();

            while(names.contains(name)){
                System.out.println("this name is already taken ,player n°"+(i+1)+", how do you want to call yourself ?");
               name = Input.readString();
            } 
            names.add(name); 
            String tileName = (name+" ").substring(0, 2);
             int cpt =0 ;
              for (Player player : players) { 
                if (player.getTileName().substring(0, 2).equals(tileName)) {
                     cpt++; 
                    } 
                } 
                String uniqueTileName = tileName + (cpt > 0 ? cpt : " "); 
            this.players.add(new Player(name,uniqueTileName));
        } 
    }

    /**
     * displays the tileName of each player
     * 
     */
    public void displayTileName(){
        for(Player player: this.players){
            System.out.println("Player "+player.getName()+" your tiles will have   ' "+player.getTileName()+" '  on them\n ");
        } 
    } 

    /**
     * returns this game's list of players
     *@return the list of players  
     */
    public ArrayList<Player> getPlayers(){
        return this.players;
    } 

    /**
     * return this game's table of actions
     * @return the map of actions
     */
    public Map<Integer,Actions> getActions(){
        return this.actions;
    } 
   

    /**
     * return this game's board 
     * @return the board 
     */
    public Board getBoard(){
        return this.board;
    } 


    /**
     * returns true if a given player has won
     * @param player the given player 
     * @return true if the given player has won
     */
    public abstract Boolean winner(Player player);


    /**
     * allows the each player to build 2 buildings on the board , this will count as the 2 first rounds 
     * @param action the index of the executed action (a build action )
     * @param ressourcesC the needed ressources to execute the action 
     */
    public void GameStarter(int action,HashMap<Ressources,Integer> ressourcesC){
       
        System.out.println("------------------------ROUND 1------------------------  \n ");
        
        for(int i=0;i< players.size();i+=1){

            // ajoute les ressources necessaires pour construire 2 building 
            for(Ressources rec: ressourcesC.keySet()){
                this.players.get(i).addRessource(rec, ressourcesC.get(rec)*2);
            }
            System.out.println("## "+ this.players.get(i).getName()+" it's your turn :\n ");
            this.board.displayBoard();
            this.players.get(i).printRessources();
            


            this.actions.get(action).execute(this.players.get(i));
        }
      
        this.DisplayRound();

        System.out.println();
        
        System.out.println("------------------------ROUND 2------------------------ \n ");
        
        for(int j=players.size()-1;j>=0;j-=1){
            this.board.displayBoard();
            this.players.get(j).printRessources();
            System.out.println("## "+ this.players.get(j).getName()+" it's your turn :\n ");
            this.actions.get(action).execute(this.players.get(j));
        } 
        
        
        this.DisplayRound();

    }
    
    
    /**
     * displays each player's tiles with their placement on the board (the line and column) and their building 
     */
    public void DisplayRound(){
        System.out.println("\n ===RESULT OF THE ROUND===\n  ");
        this.board.displayBoard();
        for(Player player : this.players){
            if(player.getTiles().isEmpty()){
                System.out.println(player.getName() + " owns  no tile \n ");
            } 
            else{
                System.out.println(player.getName() + " owns tiles : ");
                for (Land t : player.getTiles()) {
                    System.out.println(t.toString());
                }
            } 
            System.out.println("\n ");

        } 
    } 

    /**
     * return an array of the indexes of the actions that can be executed by a given player
     * @param player the given player  
     * @return the array of indexes that represent the actions that the player can execute
     */
    public ArrayList<Integer> executableActions(Player player){
        ArrayList<Integer> liste = new ArrayList<Integer>();
        for(int anAction : this.actions.keySet()){
            if(this.actions.get(anAction).canExecute(player) && anAction!=-1){
                liste.add(anAction);
                
            } 
            

        }

        return liste;
    } 

    /**
     * display the actions that can be executed by a given player
     * @param player the given player 
     */
    public void displayActions(Player player){
        ArrayList<Integer> possibleActions=this.executableActions(player);
        System.out.println("(0) nothing : do nothing \n ");
        for(int anAction : possibleActions){
            if(this.actions.get(anAction).canExecute(player) ){
                System.out.println("("+anAction+") "+this.actions.get(anAction).getName()+ " : "+this.actions.get(anAction).getDescription()+"\n ");
            } 
        }
    
     
    } 

    /**
     * allows a given player to rxecute a given action
     * @param action the index of the action that will be executed by the player 
     * @param player the given player 
     */
    public void execute(int action, Player player){
        if(action!=0){
            this.actions.get(action).execute(player);
        }  
        else{
            
            System.out.println();
            System.out.println(player.getName()+" chose to do nothing \n");
        } 
    } 

    
   

}