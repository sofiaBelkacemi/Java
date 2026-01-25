package game.actions;
import java.util.*;
import game.Ressources;
import game.building.*;
import game.io.Input;
import game.player.Player;
import game.tile.Land;
/* public class for AddWarriors */
public class AddWarriors extends Actions {
    
    private static final Random ALEA = new Random();
    private boolean random;
    /**
     *Creates a new AddWarriors action that asks the player where to add the warrior if the random is false 
     *and add it in a random tile owned by the player if random is true  
     * @param random a parameter that allows the computer to play , if set to true , coordinates given by the super.input() method are random .
     */
    public AddWarriors(boolean random) {
        super("AddWarriors", "add a warrior to a building");
        this.random=random;
    }
    /**
     * adds one warrior to one of the buildings of a given player 
     *@param player the given player 
     */
    public void execute(Player player) {
        super.execute(player);
        if (this.canExecute(player)){
            ArrayList<Land> listLand=this.getLandWithBuilding(player);
            
            if(this.random){
                
                    
                    Land selectedLand = listLand.get(ALEA.nextInt(listLand.size()));  
                    Building b = selectedLand.getBuilding();
                    b.addWarriors(1);

                    if (b.getCoef() > 5) {
                        selectedLand.setBuilding(new Camp(b.getCoef()));
                    }
                    
                    HashMap<Ressources, Integer> r = new HashMap<>();
                    r.put(Ressources.WARRIORS, 1);
                    player.consumeRessources(r);
                    player.printRessources();
                    System.out.println("deployed a warrior on "+b.getName()+" P( "+selectedLand.getX()+","+selectedLand.getY()+")");
                }
            else {

            
            try{
                System.out.println( "where do you want to deploy a warrior ?");
                this.printOptions(listLand);
                int choice = Input.readInt();
                Land selectedLand =listLand.get(choice);
                Building b=selectedLand.getBuilding();
                b.addWarriors(1);
                HashMap<Ressources,Integer> r= new HashMap<Ressources,Integer>();
                r.put(Ressources.WARRIORS, 1);
                player.consumeRessources(r);
                player.printRessources();
                System.out.println(" deployed a warrior on "+b.getName()+" P( "+selectedLand.getX()+","+selectedLand.getY()+")");

            } 
            catch(Exception e){
                System.out.println("It's impossible to deploy a warrior there");
            }
        }
        } 
    }

    /**
     * returns an arraylist of the given player's lands that have buildings other than harbors
     * @param player the given player 
     * @return the arraylist of the given player's lands that have buildings other than harbors
     */
    public ArrayList<Land> getLandWithBuilding(Player player){
        ArrayList<Land> res=new ArrayList<Land>();
        for(Land land : player.getTiles()){
            if(land.getBuilding()!=null && !(land.getBuilding() instanceof Harbor)){
                res.add(land);
            } 
        } 
        return res;
    } 
    /**
     * prints the tiles owned by the player where he can add warriors
     * @param l
     */
    private void printOptions(ArrayList<Land> l){
        for (int i = 0; i < l.size(); i++){
            Land land=l.get(i);
            System.out.println(i + " : " + land.getType()+" P("+land.getX()+","+land.getY()+")");
        }
    }
    
    /**
     * returns true if a given player can add a warrior to one of his buildings
     * @param player the given player 
     * @return true if the player can add a warrior to one of his buildings
     */
    public boolean canExecute(Player player){
            return (!this.getLandWithBuilding(player).isEmpty() && player.getRessources().containsKey(Ressources.WARRIORS) && player.getRessources().get(Ressources.WARRIORS)> 0);
    }

}
