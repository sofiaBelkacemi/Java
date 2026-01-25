package game.board;

import game.tile.*;

//Verifier que l'import fonctionne

import java.util.*;

/**
 * Public class for Board
 */
public class Board {

    private Tile[][] board;
    private Map<Integer,ArrayList<Land>> islands;
    public static int LENGTH;
    public static int WIDTH;
    private int islandId = 0;
    private static final Random ALEA = new Random();

    /**
     * Creates a new board of size LENGHT * WIDTH filled with type Sea tiles
     * @param nbPlayer the number of players 
     * @param length the length of the board
     * @param width the width of the board  
     */
    public Board(int nbPlayer,int length,int width){
        Board.LENGTH = length;
        Board.WIDTH = width;
        this.islands = new HashMap<Integer,ArrayList<Land>>();
        this.board = new Tile[LENGTH][WIDTH];
        for (int i = 0; i < LENGTH; i++){
            for (int j = 0; j < WIDTH; j++){
                this.board[i][j] = new Sea();
            }
        }
        this.createBoard(nbPlayer);
    }

    /**
     * Creates the board by placing a certain amount of playable tiles with random types
     * @param nbPlayer the amount of players
     */
    public void createBoard(int nbPlayer){
        int nbLand = nbPlayer*6 + ALEA.nextInt(Math.max(1,(LENGTH*WIDTH)/3 - nbPlayer*6));
        while (nbLand > 0) {

            int x = ALEA.nextInt(LENGTH);
            int y = ALEA.nextInt(WIDTH);

            if (this.board[x][y] instanceof Sea) {

                Tile tile = new Land(LandType.random(),this.islandId,x,y);
                ArrayList<Tile> neighbors = this.getNeighbors(x,y);

                nbLand -= 1;

                this.board[x][y] = tile;


                // If no neighbor , we add a neighboring tile , since no tile can be left alone to make an island
                if (neighbors.isEmpty()) {
                    
                    
                    int[][] coord = {{-1,0},{1,0},{0,-1},{0,1}};
                    int[] dir = coord[ALEA.nextInt(coord.length)];

                    int nX = dir[0] + x;
                    int nY = dir[1] + y;

                    while (this.outOfBounds(nX,nY)) {
                        dir = coord[ALEA.nextInt(coord.length)];

                        nX = dir[0] + x;
                        nY = dir[1] + y;
                    }
                    Tile neighborTile = new Land(LandType.random(),this.islandId,nX,nY);

                    this.board[nX][nY] = neighborTile;

                    ArrayList<Land> list =new ArrayList<Land>();
                    list.add((Land)tile);
                    list.add((Land)neighborTile);
                    this.islands.put(this.islandId,list);

                    nbLand -= 1;

                    ArrayList<Tile> neighborTileNeighbors = this.getNeighbors(nX, nY);
                    if (!neighborTileNeighbors.isEmpty()) {
                        this.merge(neighborTileNeighbors, (Land)neighborTile);
                    }

                }

                else {
                    this.merge(neighbors,(Land)tile);
                }

                this.islandId += 1;
                
            }
        }
        
    }

    /**
     * Checks if the given coordinates are out of bounds or not
     * @param x row to check
     * @param y column to check
     * @return a boolean , equal to True if the coordinates are out of bounds
     */
    public boolean outOfBounds(int x , int y) {
        return !( 0 <= x && x <= LENGTH - 1 && 0 <= y && y <= WIDTH - 1);
    }

    /**
     * Checks if given tiles are of the same island
     * @param t1 the first tile
     * @param t2 the second tile
     * @return a boolean , equal to True if t1 and t2 are part of the same island
     */
    public boolean sameIsland(Land t1 , Land t2) {
        return t1.getIdIsland() == t2.getIdIsland();
    }

    /**
     * Merges the islands in neighbors with the one having the lowest id (in other terms , replace their id with the lowest one)
     * @param neighbors the list of neighbors
     *@param theTile the tile that caused the merge 
     */
    public void merge(ArrayList<Tile> neighbors,Land theTile) {
        //trouver le plus petit id
        int minId = getMinId(neighbors);
        ArrayList<Land> minIsland=this.islands.get(minId);
        theTile.changeIdIsland(minId);
        if (!minIsland.contains(theTile)) {
            minIsland.add(theTile);
        }
        //itérer sur les voisins
        Iterator<Tile> it= neighbors.iterator();
        while (it.hasNext()){
             Land t= (Land) it.next();
             int id= t.getIdIsland();
             // si id différent de minId
             if (minId !=id){
                // récupérer l'ile à fusionner
                ArrayList<Land> island = this.islands.get(id);
                // parcourir chaque élément de l'ile à fusionner
                for(Land land : island) {
                    //changer l'id de l'élément
                    land.changeIdIsland(minId);
                    //ajouter l'élément à l'ile min
                    if (!minIsland.contains(land)) {
                        minIsland.add(land);
                    }

                }
                this.islands.put(minId,minIsland);
                //retirer l'ile fusionnée de islands
                this.islands.remove(id);

             } 

        } 
    }

    /**
     * get the lowest id between the tiles of a givent list
     * @param tiles the given list
     * @return the lowest id
     */
    public int getMinId(ArrayList<Tile> tiles) {
        Iterator<Tile> it= tiles.iterator();
        Land t= (Land) it.next();
        int id = t.getIdIsland();
        while (it.hasNext()){
             t= (Land) it.next();
             if (id > t.getIdIsland()){
                id= t.getIdIsland();
             } 

        } 
        return id;
    }

    /**
     * Returns the list of neighboring tiles in the four main cardinal directions (North,East,South,West) of the given tile
     * @param x the row of the tile
     * @param y the column of the tile
     * @return the list of neighboring tiles that aren't of type sea , which may be empty if there is none
     */
    public ArrayList<Tile> getNeighbors(int x , int y) {
        //utiliser outOfBounds() pour voir si les cases adjacentes ne sont pas hors plateau
        ArrayList<Tile> res= new ArrayList<Tile>();
        if(!(this.outOfBounds(x, y+1)) && this.board[x][y+1] instanceof Land ){
            res.add(this.board[x][y+1]) ;
        } 
        if(!(this.outOfBounds(x+1, y)) && this.board[x+1][y] instanceof Land ){
            res.add(this.board[x+1][y]) ;
        } 
        if(!(this.outOfBounds(x, y-1)) && this.board[x][y-1] instanceof Land){
            res.add(this.board[x][y-1]) ;
        } 
        if(!(this.outOfBounds(x-1, y)) && this.board[x-1][y] instanceof Land ){
            res.add(this.board[x-1][y]) ;
        } 
        return res;
 
    }

    /**
     * tells if a tile is on the shore(one of neighboring tiles in the four main cardinal directions is an instance of Sea)
     *@param x the row of the tile
     *@param y the column of the tile
     *@return true if a tile is on the shore
    */
    public boolean isNeighborOfSea(int x,int y){
        int[][] coord = {{-1,0},{1,0},{0,-1},{0,1}};
        for(int[] dir: coord){
            if(!(this.outOfBounds(x+dir[0],y+dir[1])) && this.board[x+dir[0] ][y+dir[1]] instanceof Sea ){
                return true ;
            } 
        } 
        return false;

    } 




    /**
     * Display this board
     */
    public void displayBoard(){
        for (int j = 0 ; j < WIDTH ; j++) {
            for (int t = 0 ; t < 6 - ((j-1)/10); t++) {
                System.out.print(" ");
            }
            System.out.print(j);
            System.out.print(" ");
        }

        System.out.println("");

        for (int i = 0; i < LENGTH; i++){

            System.out.print(i + " ") ;

            for (int j = 0; j < WIDTH; j++){
                  System.out.print("\033[0;90m" + "|" + "\u001B[0m") ;
                  this.board[i][j].display() ;
            }
            System.out.println("\033[0;90m" + "|\n" + "\u001B[0m") ;
         }
    }

    /**
     * Getter for board
     * @return the board
     */
    public Tile[][] getBoard() {
        return this.board;
    }
    
    /**
     * Getter for islands
     * @return the map of all islands
     */
    public Map<Integer,ArrayList<Land>> getIslands() {
        return this.islands;
    }

    /**
     * change the type of the tile of  given coordinates on the board to type land 
     *@param x the given lign
     *@param y the given column  
     */
    public void forceToLand(int x, int y) {
        Tile tile = new Land(LandType.random(),this.islandId,x,y);
        this.board[x][y] = tile ;
    }
}
