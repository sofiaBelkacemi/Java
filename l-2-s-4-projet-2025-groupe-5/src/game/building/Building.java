package game.building;

import java.util.HashMap;
import game.Ressources;
/**
 * Public class for Building
 */
public abstract class Building {

    protected String name;
    protected int dimension = 1;
    protected HashMap<Ressources,Integer> ressourcesConstruction;
    protected HashMap<Ressources,Integer> ressourcesUpgrade;

    /**
     * Creates a new Building object , though cannot be used directly has it is from an abstract class .
     * @param name name of the building , given by his descendants 
     */
    public Building(String name) {
        this.name = name;
    }

    /**
     * Sets ressources required to build the Building
     * @param ressources ressources needed
     */
    public void setRessourcesConstruction(HashMap<Ressources,Integer> ressources) {
        this.ressourcesConstruction = ressources;
    }

    /**
     * Getter for ressources
     * @return ressources needed for construction
     */
    public HashMap<Ressources,Integer> getRessourcesConstruction() {
        return this.ressourcesConstruction;
    }

    /**
     * Sets ressources required to upgrade the Building
     * @param ressources ressources needed
     */
    public void setRessourcesUpgrade(HashMap<Ressources,Integer> ressources) {
        this.ressourcesUpgrade = ressources;
    }

    /**
     * Getter for ressources
     * @return ressources needed for upgrade
     */
    public HashMap<Ressources,Integer> getRessourcesUpgrade() {
        return this.ressourcesUpgrade;
    }

    /**
     * Getter for dimension
     * @return dimension of the building
     */
    public int getDimension() {
        return this.dimension;
    }

    /**
     * Getter for name
     * @return name of the building
     */
    public String getName() {
        return this.name;
    }

    /**
     * Displays the first two letters of the building's name .
     */
    public void display() {
        System.out.print(this.name.substring(0,2));
    }
     /**
     * Returns the coefficient for ressources obtained
     * @return the coefficient
     */
    public abstract int getCoef();
    
    /**
     * Add nbWarriors to the army and upgrade if there is more than 5 warriors
     * @param nbWarriors the warriors to add
     */
    public  void addWarriors(int nbWarriors){

    } 
}