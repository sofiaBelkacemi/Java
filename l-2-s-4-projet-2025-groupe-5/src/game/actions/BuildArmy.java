package game.actions;
import java.util.*;
import game.Ressources;
import game.board.*;
import game.building.*;
import game.io.Input;
import game.player.*;
import game.tile.Land;

/**
 * Public class for BuildArmy
 */
public class BuildArmy extends Build {
    /**
     * Creates a new BuildArmy action
     * @param board board given
     * @param random a parameter that allows the computer to play , if set to true , coordinates given by the super.input() method are random .
     * @param global allows the player to place anywhere on the map , even if they don't own an harbor

     */
    private static final Random ALEA = new Random();
    public BuildArmy(Board board,boolean random,boolean global) {
        super("BuildArmy","build an army by consuming [1 WOOD ] [1 SHEEP ] [1 WHEAT ] ",board,random,global);
    }

    /**
     * Gets the coordinates then builds a new Army
     * @param player the player that builds
     */
    public void execute(Player player) {
        super.execute(player);
        // On récupère le couple des coordonnées
        // pourquoi le 3eme parametre ? int[] couple = this.getCoordsBuild(player,false,"army");
        int[] couple = this.getCoordsBuild(player,false,"army");

        int nbWarriors = 1;
        if (!this.global){
            nbWarriors= NbWarriorsDeployed(player);    
        } 
       
    
        Building army = new Army(nbWarriors);
        HashMap<Ressources,Integer> deployedW=new HashMap<Ressources,Integer>();
        deployedW.put(Ressources.WARRIORS,nbWarriors);
        player.consumeRessources(deployedW);
        
        Land tile = (Land) this.getBoard().getBoard()[couple[0]][couple[1]];
        player.gainNewTile(army, tile);

        System.out.println("Tile chosen : " + tile.getType() + " [ Line : " + couple[0] + " | Column : " + couple[1] + " ]\n");

        player.consumeRessources(army.getRessourcesConstruction());
        player.printRessources();
    }

    /**
     * Checks if the player can build or not
     * @param player player to check
     * @return a boolean equals to true if the player can build an army
     */
    public boolean canExecute(Player player) {
        Army temp = new Army(0);
        HashMap<Ressources,Integer> ressourcesC = temp.getRessourcesConstruction();
        return player.getRessources().get(Ressources.WARRIORS)>0 && super.canExecute(player, ressourcesC,false);
    }



    /**
     * return the number of warriors the given player choose to deploy 
     *@param player the given player 
     *@return  the number of warriors the given player choose to deploy 
     */
    public int NbWarriorsDeployed(Player player){
        int res=0;
        int max=5;
        int nbWarriorsPlayer=player.getRessources().get(Ressources.WARRIORS);
        if(nbWarriorsPlayer==1){
            return 1;
        } 
        if(nbWarriorsPlayer<5){
            max=nbWarriorsPlayer;
        } 

        System.out.println( "choose a number of warriors to deploy betwenn 1 and "+max+":");
        
        if (this.random) {
            return (1+ALEA.nextInt(max-1));
        }

        try {
        res = Input.readInt();
        if (res >= 1 && res <= max) {
            return res;
        } else {
            System.out.println("Invalid number. Only 1 warrior will be deployed\n ");

        }}
        catch (Exception e) {
        System.out.println("Invalid number. Only 1 warrior will be deployed\\n");
        }

        return 1;
    } 
    
}
