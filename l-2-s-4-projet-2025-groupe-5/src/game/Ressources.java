package game;

import java.util.ArrayList;

public enum Ressources {
    WOOD(true), ORE(true), WHEAT(true), SHEEP(true), SECRET_WEAPON(false), WARRIORS(false);
    private final boolean exchangeable;

    /**
     * Constructor for Ressources
     * @param exchangeable uses the value of the chosen type .
     */
    private Ressources(boolean exchangeable) {
        this.exchangeable = exchangeable;
    }

    /**
     * Accessor for ressource
     * @return the ressource of the type
     */
    static public ArrayList<Ressources> getRessourceExchangeable() {
        ArrayList<Ressources> res = new ArrayList<Ressources>();
        for (Ressources ressources : Ressources.values()){
            if (ressources.exchangeable){
                res.add(ressources);
            }
        }
        return res;
    }
}
