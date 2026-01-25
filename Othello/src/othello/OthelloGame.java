package othello ;
import othello.util.Color;
import othello.util.Directions;
import othello.util.Pawn;
import othello.util.Position;
import othello.util.Player;
import othello.Board;


/**
 * a class to represent  an othello game
 */
public class OthelloGame{
    private static final int SIZE = 8;

    private Board board;

    /* create an othello game */
    public OthelloGame(){
        this.board=new Board();

    }


    /**return the board of the othello game
     * @return the game's board 
     */
    public Board getBoard(){
        return this.board;
    }





    /**return true if a pawn of a given color can be putten in a given position
    * @param pos a given position
    * @param c a given color
    * @return true if the move is valid , false if not
    */
    public boolean isValid(Position pos,Color c){
        Board board=this.board;
        
        if(board.isEmpty(pos)){
            int x,y,i,j ;
            
            Position unePosition ;

            for(Directions uneDirection  :  Directions.values()){
                x= uneDirection.getDirection()[0];
                y = uneDirection.getDirection()[1];
        
                i =pos.getRow()+x;
                j =pos.getColumn()+y;
                unePosition=new Position(i,j) ;
                
                while(i>=0 && i<SIZE && j>=0 && j<SIZE && !(board.isEmpty(unePosition))  &&  board.getPawnAt(unePosition).getColor()!=c){
                     i=i+x;
                     j=j+y;
                     unePosition=new Position(i,j);
                }

                if (i>=0 && i<SIZE && j>=0 && j<SIZE && !(board.isEmpty(unePosition)) && board.getPawnAt(unePosition).getColor()==c && (i!=(pos.getRow()+x) | j!=(pos.getColumn()+y))){
                    return true;
                }


            }
        }
     return false ;
    }



/**return a table of boolean where each case represent a position on the board's game , it's value is true if the position is a valid move , false if not
 *@param color a given color
 *  @return a table of boolean where the position's value is true if it's a valid move , false if not
 */
public boolean[][] allValidMoves(Color color){
    boolean[][] valid = new boolean[SIZE][SIZE];
    for (int row=0;row<SIZE;row++){
        for(int col=0;col<SIZE;col++){
        valid[row][col]=this.isValid(new Position(row,col),color);
             
      }
    }
   return valid;
 }


       
/**apply the consequences of a move on a given board's positions
 * @param color a given color
 * @param pos a given position
 * 
 */
public void applyConsequence(Color color ,Position pos){
   Board b = this.getBoard();
   board.increaseNbrPawn(color);
   for (Directions direction : Directions.values()) {
     int i = direction.getDirection()[0];
     int j = direction.getDirection()[1];
     int row=pos.getRow();
     int col=pos.getColumn();
     int x=row+i;
     int y=col+j;
      while(x>=0 && x<SIZE && y>=0 && y<SIZE && !(b.isEmpty(new Position(x,y))) && b.getPawnAt(new Position(x,y)).getColor()!=color){
            x += i;
            y += j;
      }
       if (x >= 0 && x < SIZE && y >= 0 && y < SIZE && !(b.isEmpty(new Position(x,y))) && b.getPawnAt(new Position(x,y)).getColor() == color) {
            x -= i;
            y -= j;
            while (x != row || y != col) {
                b.getBoard()[x][y].flipPawn();
                b.increaseNbrPawn(color);
                b.decreaseNbrPawn(color.changeColor());
                x -= i;
                y -= j;
            }
        }
    }
}




/**place a given pawn in a given position and aplies the consequences
 * @param pos a given position
 * @param pawn a given pawn
 * @throws InvalidPositionException if the position doesn't exist
 */
public void playAtPosition(Position pos,Pawn pawn)throws InvalidPositionException{
    Board b = this.getBoard();
    
    b.putPawnAt(pos,pawn);
    Color c = pawn.getColor();
    //int row =pos.getRow();
    //int col =pos.getColumn();
    this.applyConsequence(c,pos);
}







/**return true if the current player can play , false if not
 *@param c the current player's color 
 * @return true if the current player can play , false if not
 */
public boolean canPlay(Color c){
    boolean[][] tabValid=this.allValidMoves(c);
    for (int i = 0; i < SIZE; i++) {
        for (int j = 0; j < SIZE; j++) {
            if (tabValid[i][j]) {
                return true;
            }
        }
    }
    return false;
}





/**return true if the game isn't over , false if not
 * @return true if the game isn't over , false if not
 */
public boolean notOver(){
    return (this.board.getNbrPawnBlack()+this.board.getNbrPawnWhite())<64;
}



/**
 * display the board
 */
public void displayBoard(){
  this.board.display();
}

/**return the game's winner 
 * @return the winner
 */
public Player theWinner(){
   // Board board= this.getBoard();
    int white=this.board.getNbrPawnWhite() ;
    int black=this.board.getNbrPawnBlack();
    if(black>white){
        return Player.player1;
    }
    else{
        return Player.player2;
    }
}


}








 
    



    
/**
 * 
 
public void apllyConsequence(){

}
*/

/**
 * 
 
public void playAtPosition(){

}

*/




/**
 * 




 */

