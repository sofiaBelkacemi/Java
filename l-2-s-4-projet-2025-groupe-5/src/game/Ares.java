package game;
import game.player.*;
import game.io.Input;
import java.util.*;
import game.board.*;
public class Ares {

    public static void use() {
        System.out.println("Use : Ares.java <length> <width> <nbPlayer>");
        System.out.println(" With <length> >= 10 (the length of the board)<nbPlayer> the number of player.");
        System.out.println(" <width> >= 10 (the width of the board)");
        System.out.println("<nbPlayer> >= 2 (the number of player).");
        System.exit(0);
     }
    public static void main(String[] args) {
        

        if (args.length < 3) {
            Ares.use();
        }

        System.out.println("            ---------------------------");
        System.out.println("            -----------##ARES##--------");
        System.out.println("            ---------------------------\n");

        System.out.println("      Welcome to the game Ares ! \n");


        int row = Integer.parseInt(args[0]);
        int columns = Integer.parseInt(args[1]);
        int nbplayers = Integer.parseInt(args[2]);
        if (row < 10 || columns < 10 || nbplayers < 2 || nbplayers >8){
            Ares.use();
        }
        boolean nok = true;
        System.out.println();
        System.out.println("Let's name the players : \n");


        AresGame game = new AresGame(nbplayers, row, columns);
        System.out.println();

        System.out.println("------------------------THE GOALS------------------------\n ");
        game.displayGoals();
        System.out.println("---------------------------------------------------------");
        System.out.println();
        System.out.println();
        game.displayTileName();

        System.out.println();
        System.out.println();

        System.out.println("                   LET'S GO !!! \n");

        System.out.println("For the 2 first rounds , you can build 2 armies with 1 warrior each for free :\n ");

        game.GameStarter();
        int i= 3;
        int j=0;
        Boolean end=false;
        Player winner =null;
        Player aPlayer=null;
        Board board = game.getBoard();
            
            while(! end){
                if(j==0){
                    System.out.println();
                    System.out.println("------------------------ROUND "+i+"------------------------  \n ");
                    i+=1;
                } 
                aPlayer=game.getPlayers().get(j);
                aPlayer.harvest();
                System.out.println("## "+ aPlayer.getName()+ " it's your turn :\n ");
                board.displayBoard();
                System.out.println();
                aPlayer.printRessources();
                System.out.println(" -The actions you can execute are : \n ");
                
                game.displayActions(aPlayer);

                //la liste des actions executable
                ArrayList<Integer> possibleActions=game.executableActions(aPlayer);
                nok = true;
                int action = 0;
        
                while (nok) {
                    
                    System.out.println("Choose an action to execute by entering its corresponding index :\n  ");
                    try{
                        action = Input.readInt();
                        if (possibleActions.contains(action)| action==0) {
                           nok = false;
                        } 
                        else {
                        System.out.println("There is no action available for this index, please provide a valid index :\n ");
                        }
                    }   
                    catch (java.io.IOException e) {
                        System.out.println("This is not a number , please provide a valid index :");
                    }
                }

                game.execute(action,aPlayer);
                System.out.println();

                for (Player p : new ArrayList<>(game.getPlayers())) {
                    if (p.getTiles().isEmpty()) {
                        System.out.println(p.getName() + " you have been eliminated \n ");
                        game.removePlayer(p); // removes the looser from the list of playersS
                    }
                }
                
                
                game.DisplayRound();

            



            


            if(game.getPlayers().size()==1){
                end= true;
                winner= game.getPlayers().get(0) ;
            } 

           else if (game.winner(aPlayer)){
            end= true;
            winner= aPlayer;
           } 

           j=(j+1)%game.getPlayers().size();
        } 

           
        
        
        System.out.println();
        System.out.println(" ----------------- !!! A WINNER !!! -----------------\n ");
        System.out.println("     Congrats " +winner.getName()+" you won !!");

       
    } 

}



