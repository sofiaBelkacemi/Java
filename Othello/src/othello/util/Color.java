package othello.util ;

/**
 * color for a pawn
 */
public enum Color { WHITE, BLACK;
   
   /**swich colors
    *@return the switched color 
  */
   public Color changeColor(){
    if(this==Color.BLACK){
        return Color.WHITE;

    } 
    else{
        return Color.BLACK;
    } 
    
} 
}


