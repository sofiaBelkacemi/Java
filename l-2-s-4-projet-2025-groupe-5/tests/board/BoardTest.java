package board;
import game.tile.*;
import game.board.*;
import org.junit.jupiter.api.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {
    @Test
    public void LessTilesThanTwoThirdsOfSea() {
        int count = 0;
        Board board = new Board(2,10,10);
        for (Tile[] tile : board.getBoard()) {
            for (Tile tileTile : tile) {
                if (tileTile instanceof Land) {
                    count ++;
                }
            }
        }
        assertTrue(count <= (Board.WIDTH * Board.LENGTH)/3 );
    }

    @Test
    public void EveryoneHasANeighbor() {
        Board board = new Board(2,10,10);
        Tile[][] tab = board.getBoard();
        for (int i = 0; i < Board.LENGTH; i++){
            for (int j = 0; j < Board.WIDTH; j++){
                Tile tile = tab[i][j];
                if (tile instanceof Land) {
                    assertFalse(board.getNeighbors(i, j).isEmpty());
                }
            }
        }
        
    }

   @Test 
   public void  getMinIdIsCorrect(){
    Board board = new Board(2,10,10);
    Tile tile1=new Land(LandType.FIELD,-1,1,2);
    Tile tile2=new Land(LandType.FIELD,2,3,4);

    ArrayList<Tile> list=new ArrayList<Tile>();
    list.add(tile1);
    list.add(tile2);

    assertEquals(-1,board.getMinId(list));


   } 

   @Test 
   public void  mergeIsCorrect(){
    Board board = new Board(2,10,10);
    // variable pour enregistrer les id des 2 premieres iles
    int[] theIds =new int[2];
    // variable pour enregistrer toutes les tuiles des 2 iles
    ArrayList<Tile> allIslands = new ArrayList<Tile>();

    //  le tableau id : liste des tuile  dans board
    Map<Integer,ArrayList<Land>> allIslandList = board.getIslands() ;
    int id ;



    Set<Integer> theKeys =allIslandList.keySet();
    Iterator<Integer> it_key = theKeys.iterator();
    int i=0;

    while (it_key.hasNext() && i<2) {
        id=it_key.next();
        theIds[i]= id ;
        for (Tile land :allIslandList.get(id)){ 
            allIslands.add(land);
        } 
        i++;
    } 

    board.merge(allIslands,new Land(LandType.MEADOW , 0,4,4));

    
    int minId =board.getMinId(allIslands);

    if (minId==theIds[0]){

        assertFalse(allIslandList.containsKey(theIds[1] ));
    }
    else{

        assertFalse(allIslandList.containsKey(theIds[0] ));  
    } 


    for (Tile land : allIslands){
        assertTrue(allIslandList.get(minId).contains(land));

    }
      
  } 

  @Test 
  public void isNeighborOfSeaIsCorrect(){
    Board board = new Board(7,10,10);
    
    
    board.forceToLand(4,4 );

    int[][] coord = {{-1,0},{1,0},{0,-1},{0,1}};

    for(int[] dir: coord){
        board.forceToLand(4+dir[0],4+dir[1] );
            
    } 
    assertFalse(board.isNeighborOfSea(4,4)) ;

    



  }



}