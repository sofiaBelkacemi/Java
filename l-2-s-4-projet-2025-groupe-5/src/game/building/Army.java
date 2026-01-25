package game.building;
import game.Ressources;
import java.util.HashMap;

/**
 * Public class for Army
 */
public class Army extends Building{

    /**
     * Creates a new Army
     * @param nbWarriors the number of warriors in the new army
    */
    public Army(int nbWarriors){
        super("army");
        this.dimension = nbWarriors;

        HashMap<Ressources,Integer> ressourcesC = new HashMap<Ressources,Integer>();
        ressourcesC.put(Ressources.SHEEP, 1);
        ressourcesC.put(Ressources.WOOD, 1);
        ressourcesC.put(Ressources.WHEAT, 1);
        this.setRessourcesConstruction(ressourcesC);

        HashMap<Ressources,Integer> ressourcesU = new HashMap<Ressources,Integer>();
        ressourcesU.put(Ressources.ORE, 3);
        ressourcesU.put(Ressources.WOOD, 2);
        this.setRessourcesUpgrade(ressourcesU);
    }

    /**
     * Returns the coefficient for ressources obtained
     * @return the coefficient
     */
    public int getCoef(){
        return 1;
    }

    /**
     * Add nbWarriors to the army and upgrade if there is more than 5 warriors
     * @param nbWarriors the warriors to add
     */
    public void addWarriors(int nbWarriors){
        // Lors de la réalisation des actions , afin d'ajouter des guerriers , vérifier que le nombre total ne dépasse pas 5 -> fixer une limite de placement dans le cas ou ce n'est pas un camp
        this.dimension += nbWarriors;
    }

    public void display() {
        System.out.print(this.name.substring(0,1)+this.dimension);
    }
}
