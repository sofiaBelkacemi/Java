package actions;

import static org.junit.Assert.*;

import org.junit.Test;

import game.actions.*;
import game.board.*;
import game.building.*;
import game.player.*;
import game.Ressources;
import game.tile.*;

public class BuildTest {
    @Test
    public void BuildFarmTest() {
        Player player = new Player("Kenavo","Ke ");
        Board board = new Board(2,10,15);
        Actions BF = new BuildFarm(board,true,true);
        assertFalse(BF.canExecute(player));

        player.addRessource(Ressources.ORE, 1);
        player.addRessource(Ressources.WOOD, 1);
        assertTrue(BF.canExecute(player));

        BF.execute(player);

        assertEquals(1,player.getTiles().size());
        assertEquals(0 , (int) player.getRessources().get(Ressources.ORE));
        assertEquals(0 , (int) player.getRessources().get(Ressources.WOOD));
    }
    @Test
    public void UpgradeFarmTest() {
        Building farm = new Farm();
        Player player = new Player("Perros Guirec","Pe ");
        Board board = new Board(2,10,15);
        Land tile = board.getIslands().values().iterator().next().get(0);
        Actions UF = new UpgradeFarm(board,true);

        player.gainNewTile(farm, tile);
        assertFalse(UF.canExecute(player));

        player.addRessource(Ressources.WOOD, 2);
        player.addRessource(Ressources.WHEAT, 1);
        player.addRessource(Ressources.SHEEP, 1);
        assertTrue(UF.canExecute(player));

        UF.execute(player);

        assertTrue(tile.getBuilding() instanceof Exploitation);
        assertEquals(0 , (int) player.getRessources().get(Ressources.WOOD));
        assertEquals(0 , (int) player.getRessources().get(Ressources.WHEAT));
        assertEquals(0 , (int) player.getRessources().get(Ressources.SHEEP));
    }
    @Test
    public void DestroyTest() {
        Building farm = new Farm();
        Player player = new Player("Nolwenn Leroy","No ");
        Board board = new Board(2,10,15);
        Land tile = board.getIslands().values().iterator().next().get(0);

        assertEquals(0, player.getTiles().size());

        player.gainNewTile(farm, tile);
        
        assertEquals(1, player.getTiles().size());

        player.addRessource(Ressources.WOOD, 2);
        player.addRessource(Ressources.WHEAT, 1);
        player.addRessource(Ressources.SHEEP, 1);
        Actions UF = new UpgradeFarm(board, true);
        UF.execute(player);

        assertEquals(0 , (int) player.getRessources().get(Ressources.WOOD));
        assertEquals(0 , (int) player.getRessources().get(Ressources.WHEAT));
        assertEquals(0 , (int) player.getRessources().get(Ressources.SHEEP));

        Actions D = new Destroy(board, true);
        D.execute(player);

        assertEquals(0, player.getTiles().size());
        assertEquals(1 , (int) player.getRessources().get(Ressources.WOOD));
        assertEquals(0 , (int) player.getRessources().get(Ressources.WHEAT));
        assertEquals(0 , (int) player.getRessources().get(Ressources.SHEEP));
    }
}
