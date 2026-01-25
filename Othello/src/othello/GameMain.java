
package othello ;
import othello.util.Position;
import othello.util.Color;
import othello.util.Directions;
import othello.util.Pawn;
import othello.util.Player;

import io.Input;

/**
 * Class for GameMain
 */
public class GameMain {

   public static void main(String[] args) {
    OthelloGame game = new OthelloGame();
    Player j = Player.player1;
    Color c = j.getColor();
    Board b= game.getBoard();
    while(game.notOver()){
        game.displayBoard();
        System.out.println("the number of black pawns on the board: "+b.getNbrPawnBlack());
        System.out.println("----------------------");
        System.out.println("the number of white pawns on the board: "+b.getNbrPawnWhite());
        System.out.println();
        if (game.canPlay(c)){
            boolean ok = false; 
            int row , col;
            Position pos;
            Pawn pawn ;
            while (!ok) {      
             try { 
                System.out.println(j+" ,you play with the color "+j.getColor());
                System.out.println("----------------------");

                System.out.print(" please give a row: ");
                row = Input.readInt();
                System.out.print(j+" please give a column: ");
                col = Input.readInt(); 
                
                row = row-1;
                col= col-1;
                pos=new Position(row,col);
                pawn=new Pawn(c);

                if( game.isValid(pos,c)){
                    game.playAtPosition(pos,pawn);
                    ok = true;
                }
                else{
                    System.out.println("Error: invalid given position , please chose another position" );
                    ok = false;
                }
                 
                
                }
            catch (java.io.IOException e) {   
                 ok = false; 
                 System.out.println("wrong input : please give an int");
             }
     
            catch (InvalidPositionException e) {
                ok = false;
                System.out.println("Error: " + e.getMessage() );
                
             }         
          }
          } 

    
    else {
        System.out.println(j+" you can't play");
        System.out.println("----------------------");
    }
    
    j=j.changePlayer();
    c = j.getColor();

}
game.displayBoard();
System.out.println("the game is over");
System.out.println("--------------------------------");
Player w= game.theWinner();
System.out.println("the player "+w+" won");
System.out.println("--------------------------------");


}






              




    
} 
