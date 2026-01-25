package game.actions;

import java.util.*;

import game.Ressources;
import game.building.Harbor;
import game.io.Input;
import game.player.Player;
import game.tile.Land;
/**
 * Public class to exchange 2 ressources against 1 with an harbor
 */
public class ExchangeWithHarbor extends Actions {
    protected boolean random;
    private static final Random ALEA = new Random();

    /**
     * Creates a new ExchangeWithHarbor action
     * @param random a parameter that allows the computer to play , if set to true , coordinates given by the super.input() method are random .

     */
    public ExchangeWithHarbor(boolean random) {
        super("ExchangeWithHarbor","exchange a ressource for another using an harbor ");
        this.random = random;
    }

    /**
     * Give 1 ressources to the player against 2 of the same type if he has an harbor
     * @param player the player who exchange
     */
    public void execute(Player player) {
        if (this.canExecute(player)){
            super.execute(player);
            ressourceLost(player);
            ressourceGained(player);
            player.printRessources();
            System.out.println("");
        }
    }

    /**
     * The player choose which ressource he want to give and this ressource is remove from his stock
     * @param player the player who exchange
     */
    public void ressourceLost(Player player){
        ArrayList<Ressources> l;
        l = this.ressourcesPossible(player);
        System.out.println("What resource do you want to give ?");
        this.printOptions(l);
        try {
            int choice = ALEA.nextInt(l.size());
            if (!this.random) {
                choice = Input.readInt();
            }
            HashMap<Ressources, Integer> ressourceChoose = new HashMap<Ressources, Integer>();
            ressourceChoose.put(l.get(choice), 2);
            player.consumeRessources(ressourceChoose);
            System.out.println("Ressource chosen : " + l.get(choice) + "\n");
        } catch (Exception e) {
            System.out.println("Unable to exchange this resource.");
        }
    }

    /**
     * The player choose which ressource he want to gain and this ressource is add to his stock
     * @param player the player who exchange
     */
    public void ressourceGained(Player player){
        List<Ressources> ressources = Ressources.getRessourceExchangeable();
        System.out.println("What resource do you want to receive ?");
        this.printOptions(ressources);
        try{
            int choice2 = ALEA.nextInt(ressources.size());
            if (!this.random) {
                choice2 = Input.readInt();
            }
            player.addRessource(ressources.get(choice2), 1);
            System.out.println("Ressource chosen : " + ressources.get(choice2) + "\n"); 
        } catch (Exception e) {
            System.out.println("Unable to receive this resource.");
        }
    }

    /**
     * Create the list whith the ressources that the player have in 2 or more
     * @param player the player who exchange
     * @return the list of the ressources the player can exchange
     */
    private ArrayList<Ressources> ressourcesPossible(Player player){
        ArrayList<Ressources> res = new ArrayList<Ressources>();
        for (Ressources ressource : Ressources.getRessourceExchangeable()){
            if (player.getRessources().get(ressource) >= 2){
                res.add(ressource);
            }
        }
        return res;
    }

    /**
     * Print all the ressources in the list with one number for the choice of the player
     * @param l the list of ressources
     */
    private void printOptions(List<Ressources> l){
        for (int i = 0; i < l.size(); i++){
            System.out.println(i + " : " + l.get(i));
        }
    }

    /**
     * Check if the player have enough ressources to make an exchange and if he has an harbor
     * @param player the player who want to exchange
     * @return true if the player have more than 2 ressources of the same type and an harbor, false else
     */
    public boolean canExecute(Player player){
        boolean res = false;
        boolean hasHarbor = false;
        for (Land tile : player.getTiles()){
            if (tile.getBuilding() instanceof Harbor){
                hasHarbor = true;
            }
        }
        for (Ressources ressource : Ressources.getRessourceExchangeable()){
            if (player.getRessources().get(ressource) >= 2){
                res = true;
            }
        }
        return res && hasHarbor;
    }


}