package game.building;

import java.util.HashMap;

import game.Ressources;

/**
 * Public class for Harbor
 */
public class Harbor extends Building {
    /**
     * Creates a new Harbor
     */
    public Harbor() {
        super("harbor");
        HashMap<Ressources,Integer> ressources = new HashMap<Ressources,Integer>();
        ressources.put(Ressources.SHEEP, 2);
        ressources.put(Ressources.WOOD, 1);
        this.setRessourcesConstruction(ressources);
    }

    /**
     * Returns the coefficient for ressources obtained
     */
    public int getCoef() {
        return 0;
    }
}