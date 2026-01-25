package game.tile;
import game.building.*;
import game.player.Player;


/**
 * Public class for Land
 */
public class Land implements Tile{

    private LandType landType;
    private Building building;
    private int idIsland;
    private Player player;
    protected int x;
    protected int y;

    /**
     * build a land tile with a type and an id representing it island , the values for player and building
     * are initialised at Null
     * @param  type the type of the Land
     * @param id the id of the island where this Land is situated
     * @param x the x coordinate
     * @param y the y coordinate  
     */
    public Land(LandType type,int id,int x ,int y){
        this.landType=type;
        this.idIsland=id;
        this.building=null;
        this.player=null;
        this.x = x;
        this.y = y;
    } 
    /**
     * return the land's x coordinate
     * @return the land's row
     */
    public int getX() {
        return this.x;
    }

    /**
     * return the land's y coordinate
     * @return the land's column
     */
    public int getY() {
        return this.y;
    }

    /**
     * return the land's type
     *@return the land's type 
     */
    public LandType getType(){
        return this.landType;
    } 

    /**
     * return this land's building
     *@return the land's building 
     */
    public Building getBuilding(){
        return this.building;
    } 

    /**
     * return the id of this  land's island 
     *@return the id of the land's island 
     */
    public int getIdIsland(){
        return this.idIsland;
    } 

    /**
     * return the land's player
     *@return the land's player 
     */
    public Player getPlayer(){
        return this.player;
    } 

    /**
     * return true if the land has a player , false if not 
     *@return true if the land has a player , false if not 
     */
    public boolean hasPlayer(){
        return this.player!= null;
    } 

    /**
     * set a given player to the land 
     *@param player the given player 
     */
    public void setPlayer(Player player){
        this.player=player;

    } 

    /** 
     * set a given building to the land
     *@param building2 a given building 
     */
    public void setBuilding(Building building2){
        this.building=building2;
    }

    /**
     * change  this land's current id to a new given id
     *@param newId a given id 

     */
    public void changeIdIsland(int newId){
        this.idIsland=newId;
    } 


    /**
     * return true if this land and the given land belong to the same player , false if not
     *@param aLand a given land 
     *@return true if tis land and the given one have the same owner
     */
    public boolean haveSameOwner(Land aLand){
        return this.player== aLand.player;
    } 

    

    /**
     * Display this land tile with the 2 first letters of its type.
    */
    public void display (){
        if (this.building == null) {
            System.out.print(this.landType.getColor() + "  " + this.landType.name().substring(0,2) + "   " + "\u001B[0m");
        }
        else {
            System.out.print(this.player.getTileName() + "\u001B[0m");
            System.out.print(this.landType.getColor() + this.landType.name().substring(0,2) + "\u001B[0m");
            this.building.display();
        }
    }

    /**
     * a print version of the tile with its type and its coordinates
     */
    public String toString(){
        if (this.building==null){ 
            return this.getType() + " [ Line : " + this.getX() + " | Column : " + this.getY()+ " ] \n ";
        }
        else{
            return this.getType() + " [ Line : " + this.getX() + " | Column : " + this.getY()+ " ] with building : " + this.getBuilding().getName();
        }  
    } 
}
