package building;
import game.building.*;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import game.Ressources;
import java.util.HashMap;

import org.junit.Test;

public class BuildingTest {
    @Test
    public void ArmyTest() {
        Army ar = new Army(0);
        assertTrue(ar.getCoef() == 1);
        assertTrue(ar.getDimension() == 0);

        HashMap<Ressources,Integer> m = new HashMap<Ressources,Integer>();
        m.put(Ressources.SHEEP, 1);
        m.put(Ressources.WOOD, 1);
        m.put(Ressources.WHEAT,1) ;
        assertEquals(m, ar.getRessourcesConstruction());

        HashMap<Ressources,Integer> m2 = new HashMap<Ressources,Integer>();
        m2.put(Ressources.ORE, 3);
        m2.put(Ressources.WOOD, 2);
        assertEquals(m2, ar.getRessourcesUpgrade());
    }

    @Test
    public void ArmyUpgradeTest() {
        Army ar = new Army(0);
        assertTrue(ar.getName() == "army");
        ar.addWarriors(5);
        assertTrue(ar.getDimension() == 5);
        assertTrue(ar.getCoef() == 1);
    }
}
