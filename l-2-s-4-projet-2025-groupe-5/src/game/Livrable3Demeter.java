package game;


import game.actions.*;
import game.board.*;
import game.tile.*;
import game.player.Player;

public class Livrable3Demeter {
    
    public static void use() {
        System.out.println("Use : Livrable3Demeter.java <length> and <width>");
        System.out.println(" With <length> the length of the board and <width> its width .");
        System.exit(0);
     }
     public static void main(String[] args) {
        args = new String[2];
        args[0] = "5";
        args[1] = "4";
        if (args.length < 2) {
            BoardMain.use();
        }

        System.out.println("\ne\n");
        Board board = new Board(2,Integer.parseInt(args[0]),Integer.parseInt(args[1]));

        Player player = new Player("Georges Tuséki", "cd");
        for (LandType type : LandType.values()) {
            player.addRessource(type.getRessource(), 10);
        }


       

        // Actions à réaliser
        Actions BF = new BuildFarm(board, true,true);
        Actions UF = new UpgradeFarm(board, true);
        Actions BH = new BuildHarbor(board, true,false);
        Actions EX = new ExchangeRessource(true);
        Actions EXH = new ExchangeWithHarbor(true);
     
        Actions BT = new BuyThief(1);
        

        System.out.println("            -----------------------");
        System.out.println("            --------DEMETER--------");
        System.out.println("            -----------------------\n");

        board.displayBoard();
        player.printRessources();;

        // On éxécute les actions
        System.out.println("------------------------------");
        BF.execute(player);
        board.displayBoard();

        System.out.println("------------------------------");
        UF.execute(player);
        board.displayBoard();

        System.out.println("------------------------------");
        BH.execute(player);
        board.displayBoard();

        System.out.println("------------------------------");
        EX.execute(player);
        board.displayBoard();

        System.out.println("------------------------------");
        EXH.execute(player);
        board.displayBoard();
        
        System.out.println("------------------------------");
        BT.execute(player);

        board.displayBoard();

        System.out.println("------------------------------");
        System.out.println(player.getName() + " owns tiles : ");
        for (Land t : player.getTiles()) {
            System.out.println(t.getType() + " [ Line : " + t.getX() + " | Column : " + t.getY() + " ] with building : " + t.getBuilding().getName());
           
        }
    }
}