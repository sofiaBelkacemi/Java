package game;


import game.actions.*;
import game.board.*;
import game.tile.*;
import game.player.Player;

public class Livrable3Ares {
    public static void use() {
        System.out.println("Use : Livrable3Ares.java <length> and <width>");
        System.out.println(" With <length> the length of the board and <width> its width .");
        System.exit(0);
     }
     public static void main(String[] args) {
       
        if (args.length < 2) {
            BoardMain.use();
        }

        // créer les bâtiments
        Board board = new Board(2,Integer.parseInt(args[0]),Integer.parseInt(args[1]));
      
        // Board board = new Board(2,10,10);

        Player player = new Player("Georges TuséPaskiCetteFois", "ab");
        player.addRessource(Ressources.WARRIORS, 30);
        for (LandType type : LandType.values()) {
            player.addRessource(type.getRessource(), 10);
        }


      
   
        // Actions à réaliser
        Actions BA = new BuildArmy(board, true,true);
            
        
        Actions AW = new AddWarriors(true);
        Actions UA = new UpgradeArmy(board, true);
        Actions A5W= new Add5WarriorsToStock();

        Actions BH = new BuildHarbor(board, true,false);
        Actions EX = new ExchangeRessource(true);
      
        
        Actions BS = new BuySecretWeapon();

        System.out.println("            ----------------------");
        System.out.println("            ---------ARES---------");
        System.out.println("            ----------------------\n");

        board.displayBoard();
        player.printRessources();;

        // On éxécute les actions
        BA.execute(player);
        board.displayBoard();
        while(player.getRessources().get(Ressources.WARRIORS)>25){
            System.out.println("------------------------------");
             AW.execute(player);
             board.displayBoard();
        } 
        System.out.println("------------------------------");
        UA.execute(player);
        board.displayBoard();
        System.out.println("------------------------------");
        A5W.execute(player);
        player.printRessources();
        board.displayBoard();
        System.out.println("------------------------------");
        BH.execute(player);
        board.displayBoard();
        System.out.println("------------------------------");
        EX.execute(player);
        board.displayBoard();
        System.out.println("------------------------------");
        BS.execute(player);
        player.printRessources();

        board.displayBoard();

        System.out.println(player.getName() + " owns tiles : ");
        for (Land t : player.getTiles()) {
            System.out.println("------------------------------");
            System.out.println(t.getType() + " [ Line : " + t.getX() + " | Column : " + t.getY() + " ] with building : " + t.getBuilding().getName());
            }
    }
}