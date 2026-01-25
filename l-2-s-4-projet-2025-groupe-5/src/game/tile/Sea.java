package game.tile;

/**
 * Public class for Sea
 */
public class Sea implements Tile{

    /**
     * Display this sea tile
    */
    public void display (){
        System.out.print("\033[0;36m" + "~~~~~~~" + "\u001B[0m");
    }

}
