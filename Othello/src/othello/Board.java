package othello ;
import othello.util.*;
/*
import othello.util.Directions;
import othello.util.Pawn;
import othello.util.Position; */



/**
 * a class to represent the board of an othello game
 */
public class Board{
    private static final int SIZE = 8;
    private Position [][] board ;
    private int nbrPawnWhite ;
    private int nbrPawnBlack ;

    /**create a board before the play and place the four initial pawns  */
    public Board(){
        this.board= new Position[SIZE][SIZE];

        for(int i=0;i<SIZE;i++){
            for(int j=0;j<SIZE;j++){

                 this.board[i][j]= new Position(i,j) ;

            } 
                
         }

        this.board[3][3].placePawn(new Pawn(Color.WHITE));
        this.board[4][4].placePawn(new Pawn(Color.WHITE));
        this.board[3][4].placePawn(new Pawn(Color.BLACK));
        this.board[4][3].placePawn(new Pawn(Color.BLACK));


        this.nbrPawnWhite=2;
        this.nbrPawnBlack=2;


     }


    /**return the table that represent the board
     * @return the table that represent the board
     */
    public Position [][] getBoard(){
        return this.board;
    }
    /**return the case in a  given position of the board
     *@param pos a given position 
     * @return case in a  given position of the board
     */
    
    public Position getPosition(Position pos){
        int x = pos.getRow();
        int y = pos.getColumn();
        return this.board[x][y];
    }
    

    /**return the pawn placed in the given position
     * @param position the position of the wanted pawn
     * @return the pawn placed in the given position
     */
    

    public Pawn getPawnAt(Position position){
        Position pos= this.getPosition(position);
        return pos.getPawn() ;
        

    }

    /** return the number of white pawns on the board 
     * @return the number of white pawns on the board 
     */

    public int getNbrPawnWhite(){
        return this.nbrPawnWhite;
    }

    /**return the number of black pawns on the board 
     * @return the number of black pawns on the board
     */

    public int getNbrPawnBlack(){
        return this.nbrPawnBlack;
    }



     /**return true if the given position on the boardd is empty , false if not 
      *@param pos a given position 
     * @return  true if the given position on the boardd is empty , false if not 
     */
    public boolean isEmpty(Position pos){
        Position position =this.getPosition(pos) ;
        return position.isEmpty();
    }


    /**put a given  pawn in a given position
      * @param pos the position where we are placing the pawn
      *@param pawn a given pawn 
      * @throws InvalidPositionException if the given position doesn't exist on the board ( position is negative  or  position is over 64)
     */
    public void putPawnAt(Position pos,Pawn pawn)throws InvalidPositionException  {
        int x = pos.getRow();
        int y = pos.getColumn();
        try{ this.board[x][y].placePawn(pawn);}

        catch(ArrayIndexOutOfBoundsException e){
            throw new InvalidPositionException("invalid position"+ pos);
        }



    }

    /** increase the number of the given color's pawns 
     * @param c the color's pawns we'll increase the number of
     */
    public void increaseNbrPawn(Color c){
        if(c == Color.WHITE){
            this.nbrPawnWhite++;

        }
        else{
            this.nbrPawnBlack=this.nbrPawnBlack+1;
        }
    }


   /** decrease the number of the given color's pawns 
     * @param c the color's pawns we'll decrease the number of
     */
    public void decreaseNbrPawn(Color c){
        if(c == Color.WHITE){
            this.nbrPawnWhite--;

        }
        else{
            this.nbrPawnBlack=this.nbrPawnBlack-1;
        }
    }








    public void display(){
        String piece;
        Position pos ;
        System.out.println("_______________________");
        System.out.println("  1 2 3 4 5 6 7 8 ");

        for(int row=0; row<SIZE;row++){
             System.out.print((row + 1) + " ");
            for (int col = 0; col < SIZE; col++) {
                pos=new Position(row,col);
                if (this.isEmpty(pos)){
                    piece=".";

                }
                else{
                piece = this.getPawnAt(pos).toString();

                }
                System.out.print( piece + " ");
            }
            System.out.println();
            
        }

        System.out.println("_______________________");

    }





}




