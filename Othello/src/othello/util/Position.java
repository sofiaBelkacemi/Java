package othello.util ;


/** a class for a position with coordinates(x,y) in an othello's game board  it can contain a paw or not  */
public class Position {

   private int row;
   private int column;
   private Pawn pawn;

  

   /** create a position with coordinates x and y  without a paw
   * @param x the row of this position's coordinates
   * @param y the column of this position's coordinates
   */
   public Position(int x ,int y){
    this.row=x;
    this.column=y;
    this.pawn=null;

   }


    /**return the line of this position
    * @return this position's row
   */
   public int getRow(){
    return this.row;
   }

   /**return the column of this position
    * @return this position's column 
   */
   public int getColumn(){
    return this.column;
   }

   /**return this position's pawn
    * @return the pawn placed in this position
    */
   public Pawn getPawn(){
    return this.pawn;
   }
   

    
   /** place a pawn in this position if it's empty
  * @param pawn the pawn we're placing in this position
   */
    public void placePawn(Pawn pawn){
    this.pawn=pawn;
   }


   /**return true if the position is empty , false if not
    * @return true if the position is empty , false if not
    */
   public boolean isEmpty(){
    return this.pawn==null ;
   }

   /** flips the pawn placed in this position to black if it was white , or to white if it was black 
    * 
   */
   public void flipPawn(){
     this.pawn.changeColor();
   }

   
   /**return true if this position and the other positon are equals ,false if not
    * @return true if this position and the other given position are equals , false if not
   */

   public boolean equals(Object o){
       if(!(o instanceof Position)){
          return false;
       }
       Position other = (Position) o;
       return (other.row== this.row && other.column==this.column);
   }

  

   

  

  


 




/**
    * provide a string representation for this position
    * 
    * @return a string representation for this position object
    */
    public String toString(){
      int x = this.row ;
      int y = this.column;

      return "("+x+","+y+")";
          
    }







}