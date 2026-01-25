package othello.util ;

/**
 * the players of the othello's game
 */
public enum Player {player1(Color.BLACK),player2(Color.WHITE);

private final Color color;
private Player(Color value){
    this.color=value ;
}

/**
 * return the player's color
 * @return the player's color
 */
public Color getColor(){
    return this.color;
}

/**switch players
 * @return the other player
 * 
 */
public Player changePlayer(){
    if(this==Player.player1){
        return Player.player2;

    } 
    else{
        return Player.player1;
    } 
    
} 
}