package game;
import java.util.ArrayList;
import java.util.HashMap;

import game.board.*;
import game.building.*;
import game.tile.*;
import game.io.*;
public class Livrable2 {
    
    public static void use() {
        System.out.println("Use : BoardMain.java <length> and <width>");
        System.out.println(" With <length> the length of the board and <width> its width .");
        System.exit(0);
     }
     public static void main(String[] args) {

        args[1] = "5";
        args[2] = "5";
        if (args.length < 2) {
            BoardMain.use();
        }

        // créer les bâtiments
        Board board = new Board(2,Integer.parseInt(args[0]),Integer.parseInt(args[1]));
        board.displayBoard();
        Building port= new Harbor();
        Building ferme = new Farm();
        Building exploitation = new Exploitation();
       
        Building armee= new Army(5);
        Building camp= new Camp(5);
     

        // on ùet les bâtiments dans une liste
        ArrayList<Building> buildings = new ArrayList<Building>();
        buildings.add(port);
        buildings.add(ferme);
        buildings.add(exploitation);
        buildings.add(armee);
        buildings.add(camp);


        // afficher les ressources pour construire chaque bâtiment
        for (Building b : buildings){
            System.out.printf("\n" + b.getName() + ", cost -> ");
            HashMap<Ressources, Integer> listRes = new HashMap<Ressources, Integer>(); 
            if (b instanceof Camp |b instanceof Exploitation ){
                listRes = b.getRessourcesUpgrade();
            }
            else{
                listRes = b.getRessourcesConstruction();
            }
            for(Ressources ressource : listRes.keySet()) {
                System.out.printf(ressource + " : " + listRes.get(ressource) + " ");
            }
        }
        System.out.println("\n\n");

        
        // positionner les bâtiments sur des tuiles
        for (Building b : buildings){
        boolean ok = false;
        while (!ok) {
            try{
                System.out.println("To place the " + b.getName());    
                System.out.println("Chose a row");
                int ligne = Input.readInt();
                System.out.println("Chose a column");
                int colonne = Input.readInt();
                if(! board.outOfBounds(ligne, colonne)){
                    if (! (board.getBoard()[ligne][colonne] instanceof Sea)){

                        Land t = (Land) board.getBoard()[ligne][colonne];
                        if (t.getBuilding() == null){
                            // verifier que si b est port alors t à coté de la mer
                            if (b.getName()!= "harbor"| board.isNeighborOfSea(ligne,colonne) ){ 
                            t.setBuilding(b);               
                            System.out.println(b.getName() + " has been set on (" + ligne + ", " + colonne + ")\n");
                            ok= true;
                            }
                        }
                    }
                }
            }
            catch (java.io.IOException e) {   
                ok = false; 
                System.out.println("wrong input : please give an int");
                }
            }
            board.displayBoard();
        }


    //afficher les ressources récoltées pour l'ensemble des tuiles possédant un bâtiment
    for (int i =0; i < Board.LENGTH; i++){
        for (int j =0; j < Board.WIDTH; j++){
            if(!(board.getBoard()[i][j] instanceof Sea)){
                Land t = (Land) board.getBoard()[i][j];
                if (t.getBuilding() != null){
                    System.out.println("Tile("+ i + ", "+ j + ") produces " + t.getBuilding().getCoef() + " " + t.getType().getRessource());
                }
            }
        }
    }
    
}
}


