package game.player;
import game.tile.*;
import game.Ressources;
import game.building.*;
import java.util.*;

/**
 * Public class for Player
 */
public class Player {
    private HashMap<Ressources,Integer> ressources ;
    private String name ;
    private ArrayList<Land> tiles ;
    private String tileName;

    /**
     * build a player with a given name , his tiles , his ressources and the index of his color, the secret weapon is 
     * initialised at false
     * @param name the given name 
     *@param tileName what is displayed on the player's tiles to know that they are theirs
     */
    public Player(String name,String tileName){
        // La chaine de caractères " " est indispensable , dans le cas ou un joueur entrerait un nom de 1 caractère , le programme planterait car lors de l'affichage , il essaierait de réaliser une coupure (substring) en gardant deux caractères , or , il n'y en aurait qu'un , se qui causerait une outOfBounds exception
        this.name= name + " ";
        this.tileName= tileName;
        this.tiles =new ArrayList<Land>();
        this.ressources= new HashMap<Ressources,Integer> ();
        for (Ressources ressource : Ressources.getRessourceExchangeable()){
            this.addRessource(ressource, 0);
        }
    } 

    /**
     * changes the tileName to the new given tileName
     * @param  newTileName the new given tileName
     */
    public void setTileName(String newTileName){
        this.tileName= newTileName;
    } 

    /**
     * return this player's tileName
     * @return tileName
     */
    public String getTileName(){
        return this.tileName;
    } 
    /*
     * return a boolean , true if the player has a secret weapon , false if not
     */
    public boolean hasSecretWeapon(){
        return this.ressources.containsKey(Ressources.SECRET_WEAPON) && this.ressources.get(Ressources.SECRET_WEAPON) >= 1;
    } 

    /**
     * return this player's name
     * @return this player's name 
     */
    public String getName(){
        return this.name;
    } 

    

    /**
     * return this player's tiles
     *  @return this player's tiles
     */
    public List<Land> getTiles(){
        return this.tiles;
    }  

    /**
     * return this player's ressources
     *@return this player's ressources  
     */
    public HashMap<Ressources,Integer> getRessources(){
        return this.ressources;
    } 


    /**
     * set a given building on a given tile and add it to the player's tiles
     *@param building given building 
     *@param tile a given tile 
     **/
    public void gainNewTile(Building building ,Land tile){
        tile.setBuilding(building);
        tile.setPlayer(this);
        this.tiles.add(tile);
    } 

    /**
     * Removes the tile from the player's list
     * @param t the tile
     */
    public void removeTile(Land t) {
        this.tiles.remove(t);
    }

    /**
     * add a given ressource to this player's table of ressources a given amount 
     * of time
     *@param ressource a givenname of ressource 
     *@param coeff the amount gained   
     */
    public void addRessource(Ressources ressource,int coeff){
        int val=0;
        if (this.ressources.containsKey(ressource) ){
            val = this.ressources.get(ressource);
        
        } 
        val+=coeff;
        this.ressources.put(ressource,val);
    } 


    /**
     * consumes a given number of goven ressources from this player's table of ressources 
     *@param mapRessource a map of ressource with the amount that has to be consumed  
     */
    public void consumeRessources(HashMap<Ressources,Integer> mapRessource){
        Set<Ressources> keys= mapRessource.keySet();
        Iterator<Ressources> it= keys.iterator();
        while(it.hasNext()){
            Ressources rsrc = it.next();
            int v= this.ressources.get(rsrc)- mapRessource.get(rsrc);
            this.ressources.put(rsrc,v);
    }
    } 

    /**
     * harvest the ressources given by all the tiles this player owns
     * and add them to his table of ressources 
     */
    public void harvest(){
        for(Land land : this.tiles){
            this.addRessource(land.getType().getRessource(),land.getBuilding().getCoef());
        } 
    } 


    /**
     * return true if the player has a harbor,false if not
     * @return true if this player owns a harbor , false if not
     */
    public boolean hasHarbor(){
        boolean found=false;
        Iterator<Land> it= tiles.iterator();
        
        while( !(found) && it.hasNext()) {
            found = (it.next().getBuilding().getName()=="harbor");

        }
        return found ;
    }

    /**
     * Prints the ressources of the player 
     */
    public void printRessources() {
        System.out.println("Player " + this.name + " has ");
        for (Ressources res : this.ressources.keySet()) {
            System.out.print("[" + this.ressources.get(res) + " " + res + "]");
        }
        System.out.println("\n");
        System.out.println("[*** Number of point: "+ this.nbPoints()+" ***] ");
        System.out.println("\n");
    }

    /**
     * Returns the amount of points earned by the player
     * @return the amount of points the player has
     */
    public int nbPoints() {
        if (!this.tiles.isEmpty() ){
        int pts = 0;
        ArrayList<Integer> islands = new ArrayList<Integer>();
        
        for (Land t : this.tiles) {
            // Harbor gives 0 , Farm 1 and Exploitation 2
            pts += t.getBuilding().getCoef();

            // Counts how many islands the player has
            if (!islands.contains(t.getIdIsland())) {
                islands.add(t.getIdIsland());
            }
        }

        // We substract 1 to the amount of islands , because those are bonus points , and you need at least two islands to get one .
        return pts + Math.min(islands.size(),3) - 1;

    }
    return  0;
    }
    

}
