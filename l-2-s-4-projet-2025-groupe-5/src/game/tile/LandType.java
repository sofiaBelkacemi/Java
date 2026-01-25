package game.tile;
import game.Ressources;
import java.util.*;

/**
 * Public enumeration for LandType
 */
public enum LandType {
    // Pour ajouter un type de tuile dans le plateau , il suffit d'ajouter un élément à l'énumération
    // Pour ajouter un type de ressource dans un type de tuile , il faut ajouter une virgule et mettre le type que l'on veut ajouter . Ex : "WOOD" -> "WOOD,SHEEP"
    FOREST(Ressources.WOOD),MOUNTAIN(Ressources.ORE),MEADOW(Ressources.SHEEP),FIELD(Ressources.WHEAT);
    private final Ressources ressource;
    private static final Random ALEA = new Random();

    /**
     * Constructor for LandType
     * @param value uses the value of the chosen type .
     */
    private LandType(Ressources value) {
        this.ressource = value;
    }

    public String getColor() {
        return Colors.values()[this.ordinal()].col;
    }

    /**
     * Accessor for ressource
     * @return the ressource of the type
     */
    public Ressources getRessource() {
        return this.ressource;
    }

    /**
     * Returns a random type from the enumeration
     * @return a random type from the enumeration
     */
    public static LandType random() {
        return LandType.values()[ALEA.nextInt(LandType.values().length)];
    }
}