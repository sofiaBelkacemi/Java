package othello.util ;

/**
 * the directions for the othello's game
 */
public enum Directions {North(new int[]{-1,0}),South(new int[]{1,0}),East(new int[]{0,1}),West(new int[]{0,-1}),NorthEast(new int[]{-1,1}),NorthWest(new int[]{-1,-1}),SouthEast(new int[]{1,1}),SouthWest(new int[]{1,-1});

private final int[] tableDir;

private Directions(int[] value){
    this.tableDir=value ;
}


public int[] getDirection(){
    return this.tableDir;
}

}
