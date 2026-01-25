package game.building;

import java.util.HashMap;

import game.Ressources;

public class Camp extends Building{
    public Camp(int nbWarriors) {
        super("camp");
        HashMap<Ressources,Integer> ressourcesC = new HashMap<Ressources,Integer>();
        ressourcesC.put(Ressources.ORE, 3);
        ressourcesC.put(Ressources.WOOD, 2);
        this.setRessourcesConstruction(ressourcesC);

        this.dimension=nbWarriors;
    }
    /**
     * Returns the coefficient for ressources obtained
     * @return the coefficient
     */
    public int getCoef(){
        return 2;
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
