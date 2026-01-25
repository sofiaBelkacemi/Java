package game.board;

import game.tile.*;
import game.actions.*;
import game.building.*;
import game.player.*;

import java.util.*;

public class BoardMain {
    public static void use() {
        System.out.println("Use : BoardMain.java <length> and <width>");
        System.out.println(" With <length> the length of the board and <width> its width .");
        System.exit(0);
     }
    public static void main(String[] args) {
        //Décommenter à la fin
        //if (args.length < 2) {
        //    BoardMain.use();
        //}
        //Board board = new Board(2,Integer.parseInt(args[0]),Integer.parseInt(args[1]));



        //à supprimer à la fin
        Board board = new Board(2,10,15);
        Collection<ArrayList<Land>> li = board.getIslands().values();
        Iterator<ArrayList<Land>> it = li.iterator();

        Building  building = new Farm();
        Land t = it.next().get(0);

        Player player = new Player("Pok","po");

        /*
        ArrayList<Actions> actionsDemeter = new ArrayList<Actions>();
        Actions action = (Actions) new BuildHarbor(board);
        actionsDemeter.add(action);

        
        Iterator<Actions> itA = actionsDemeter.iterator();
        Actions act = itA.next();
        act.print();
        act.execute(player);
        */

        //Faire deux main , un pour Demeter , un pour Ares , contenant les actions respectives
        //Déterminer les actions possibles à chaque tour de joueur TOUDOUX

        player.gainNewTile(building, t);
        //Le upgrade est obligatoirement après un gainNewTile , sinon erreur sur pointeur null

        board.displayBoard();

        System.out.println("Building : " + t.getBuilding().getName() + " , on tile : " + t.getType() + " , gives ressource : " + t.getType().getRessource()+ " , amount : " + t.getBuilding().getCoef());
        player.harvest();
        System.out.println("Player ressources : " + player.getRessources());


        Actions BF = new BuildFarm(board,false,false);
        System.out.println(BF.toString());
        BF.execute(player);

        board.displayBoard();

        Actions UF = new UpgradeFarm(board,false);
        System.out.println(UF.toString());
        UF.execute(player);

        board.displayBoard();

        for (Land l : player.getTiles()) {
            System.out.println("Building : " + l.getBuilding().getName() + " , on tile : " + l.getType() + " , gives ressource : " + l.getType().getRessource()+ " , amount : " + l.getBuilding().getCoef());
        }
        player.harvest();
        System.out.println("Player ressources : " + player.getRessources());

        Actions D = new Destroy(board, false);
        System.out.println(D.toString());
        D.execute(player);

        board.displayBoard();

        for (Land l : player.getTiles()) {
            System.out.println("Building : " + l.getBuilding().getName() + " , on tile : " + l.getType() + " , gives ressource : " + l.getType().getRessource()+ " , amount : " + l.getBuilding().getCoef());
        }
        player.harvest();
        System.out.println("Player ressources : " + player.getRessources());
    }
}