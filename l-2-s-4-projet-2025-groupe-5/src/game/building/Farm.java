package game.building;
import java.util.HashMap;
import game.Ressources;
/**
 * Public class for Farm
 */
public class Farm extends Building {
    /**
     * Creates a new Farm
     */
    public Farm() {
        super("farm");

        HashMap<Ressources,Integer> ressourcesC = new HashMap<Ressources,Integer>();
        ressourcesC.put(Ressources.ORE, 1);
        ressourcesC.put(Ressources.WOOD, 1);
        this.setRessourcesConstruction(ressourcesC);

        HashMap<Ressources,Integer> ressourcesU = new HashMap<Ressources,Integer>();
        ressourcesU.put(Ressources.WOOD, 2);
        ressourcesU.put(Ressources.WHEAT, 1);
        ressourcesU.put(Ressources.SHEEP, 1);
        this.setRessourcesUpgrade(ressourcesU);
    }

    /**
     * Returns the coefficient for ressources obtained
     */
    public int getCoef(){
     return this.dimension;
  
    }
}