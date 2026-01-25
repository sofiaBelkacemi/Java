package tile;
import java.util.*;

import game.Ressources;
import game.building.*;
import game.tile.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import game.player.*;

public class LandTest {

    private Land land1;
    private Land land2;

    @BeforeEach
    public void before(){
        this.land1 = new Land(LandType.FIELD, 1,1,1);
        this.land2 = new Land(LandType.MOUNTAIN, 1,2,2);
    }

    @Test
    public void addPlayerTest(){
        assertFalse(this.land1.hasPlayer());
        Player player = new Player("hugo","hu ");
        this.land1.setPlayer(player);
        assertTrue(this.land1.hasPlayer());
    }

    @Test
    public void addBuildingTest(){
        Building b = new Harbor();
        assertNull(this.land1.getBuilding());
        this.land1.setBuilding(b);
        assertEquals(b, this.land1.getBuilding());
    }

    @Test
    public void changeIdIslandTest(){
        assertEquals(1, this.land2.getIdIsland());
        this.land2.changeIdIsland(2);
        assertEquals(2, this.land2.getIdIsland());
    }

    @Test
    public void haveSameOwnerTest(){
        Player hugo = new Player("hugo","hu ");
        this.land1.setPlayer(hugo);
        this.land2.setPlayer(new Player("FISH","FI "));
        assertFalse(this.land2.haveSameOwner(this.land1));
        this.land2.setPlayer(hugo);
        assertTrue(this.land2.haveSameOwner(this.land1));
    }

    @Test
    public void getRessourcesTest(){
        ArrayList<Ressources> ressources = new ArrayList<Ressources>();
        ressources.add(land1.getType().getRessource());

        ArrayList<Ressources> ressourcesAttendues = new ArrayList<Ressources>();
        ressourcesAttendues.add(Ressources.WHEAT);

        assertEquals(ressourcesAttendues , ressources);
    }

}
