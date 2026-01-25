package  othello.util;

/**
 * a class to represent a pawn from an othello game
 */
public class Pawn {

    private Color color ;
   
    /**  create a pawn with a designated color 
    * @param c the pawn's designated color
    */
    public Pawn(Color c){
        this.color= c ;
    }


    /**  return the pawn's color 
    *@return this pawn's color
    */
    public Color getColor(){
        return this.color;
    }

    /** change the pawn's color
     * 
    */
    public void changeColor(){
        this.color=this.color.changeColor();
    }

     /**return true if this pawn and the other pawn are equals ,false if not
    * @return true if this pawn and the other given pawn are equals , false if not
    */

    public boolean equals(Object o){
       if(!(o instanceof Pawn)){
          return false;
       }
       Pawn other = (Pawn) o;
       return (other.color== this.color);
   }

/**
    * provide a string representation for this pawn
    * 
    * @return a string representation for this pawn object
    */
    public String toString(){
        
         if (this.color==Color.WHITE) {
         return "W";
        }
         else {
         return "B";
        }    
    }

    

}