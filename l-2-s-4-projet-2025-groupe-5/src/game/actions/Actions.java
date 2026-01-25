package game.actions;

import java.util.HashMap;

import game.Ressources;
import game.player.*;
/**
 * Public class for Actions
 */
public abstract class Actions {
    protected String name;
    protected String description ;
  
    protected HashMap<Ressources, Integer> ressources;


    /**
     * Creates a new action with a name, a description and a map for potential needed ressources
     * @param name name of the action
     * @param description the description of the action 
     * 
     */
    public Actions(String name, String description) {
        this.name = name;
        this.ressources = new HashMap<Ressources, Integer>();
        this.description= description ;
        
    } 
    
    /**
     * a string version of the action
     */
    public void print() {
        System.out.println("Action : " + this.name);
    }

    /**
     * allows a given player to execute the action ( only displays the action's name here)
     * @param player the given player
     */
    public void execute(Player player){
        this.print();
    } 
    /**return true if the action can be executed , false if not
     * @param player the given player
     * @return true if the action can be executed , false if not
     */
    public abstract boolean canExecute(Player player);


    /**
     * return the action's name
     *@return the action's name
     */
    public String getName(){
        return this.name;
    } 

    /**
     * return the action's description
     *@return the action's description 
     */
    public String getDescription(){
        return this.description;
    } 

}