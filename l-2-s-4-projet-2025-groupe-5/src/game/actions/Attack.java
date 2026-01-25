package game.actions;

import java.util.*;
import game.board.*;
import game.building.*;
import game.io.Input;
import game.player.*;
import game.tile.*;
/** Public class for Attack */
public class Attack extends Actions{
    private static final Random ALEA = new Random();
    private Board board;

    /**
     * Creates a new Attack action with a given board 
     * @param board the given board 
     */
    public Attack(Board board) {
        super("Attack", "attack a neihbouring tile");
        this.board = board;
    }

    /**
     * The player attack one of his neighbor and the looser loose one warrior
     * @param player the player who attack
     */
    public void execute(Player player) {
        super.execute(player);
        if (this.canExecute(player)){
            Map<Integer,Land> l;
            l = this.getAttackPossible(player);
            System.out.println("what tile do you want to attack ?");
            Land tileChoose2 = this.tileChoose(l);
            if (tileChoose2 == null){
                return;
            }
            Player player2 = tileChoose2.getPlayer();

            Map<Integer,Land> tilesPlayer = new HashMap<Integer,Land>();
            int i=0;
            for (Tile neighbor : this.board.getNeighbors(tileChoose2.getX(), tileChoose2.getY())){
                if (((Land) neighbor).getPlayer() == player){
                    tilesPlayer.put(i,(Land) neighbor);
                    i+=1;
                }
            }
            System.out.println("with what tile do you want to defend yourself ?");
            Land tileChoose1 = this.tileChoose(tilesPlayer);
            if (tileChoose1 == null){
                return;
            }
            int secret_weapon1 = this.secretWeapon(player);
            int secret_weapon2 = this.secretWeapon(player2);
            
            int score1 = rollDice(tileChoose1.getBuilding().getDimension(), secret_weapon1);
            int score2 = rollDice(tileChoose2.getBuilding().getDimension(), secret_weapon2); 
            System.out.println();
            System.out.println();
            if(score1==score2){
                System.out.println("it's a tie !\n ");
                return;
            } 
            Player looser= player2;
            if (score1 > score2){
                
                Building building = tileChoose2.getBuilding();
                if (building.getDimension() > 1){
                    if (building instanceof Camp){
                        ((Camp)building).addWarriors(-1);
                    }
                    else{
                        ((Army)building).addWarriors(-1);
                    }
                }
                else{
                    tileChoose2.getPlayer().removeTile(tileChoose2);
                    tileChoose2.setBuilding(null);
                    tileChoose2.setPlayer(null);
                }
            }
            else {
                looser= player;
                Building building = tileChoose1.getBuilding();
                if (building.getDimension() > 1){
                    if (building instanceof Camp){
                        ((Camp)building).addWarriors(-1);
                    }
                    else{
                        ((Army)building).addWarriors(-1);
                    }
                }
                else{
                    tileChoose1.getPlayer().removeTile(tileChoose1);
                    tileChoose1.setBuilding(null);
                    tileChoose1.setPlayer(null);
                }
            }

            System.out.println(looser.getName()+" lost the battle");
        }

        
    }

    /**
     * The player choose a tile in the list in parameter
     * @param l the list of tile possible
     * @return the tile choosen
     */
    public Land tileChoose(Map<Integer,Land> l){
        this.printOptions(l);
        boolean nok=true;
        int choice = 0;
        while(nok){ 
            try{
                choice = Input.readInt();
                if (l.containsKey(choice)) {
                    nok = false;
                } 
                else {
                System.out.println("invalid index of tile , please enter the index of the tile you want to attack : \n ");
                }
            } 
            catch (Exception e) {
                System.out.println("It's impossible to attack this tile\n ");
            }
        } 
        return l.get(choice);
    }

    /**
     * Ask to the player if he want to use a secret weapon
     * @param player the player
     * @return 1 if he play a secret weapon, 0 else
     */
    public int secretWeapon(Player player){
        if (player.hasSecretWeapon()){
            System.out.println(player.getName() + ", do you want to use your secret weapon ? 1 : yes / 0 : no ");
            try{
                int secret_weapon = Input.readInt();
                if (secret_weapon == 0 || secret_weapon == 1){
                    return secret_weapon;
                }
            }
            catch(Exception e) {
                System.out.println("This action is not possible\n ");
            }
        }
        return 0;
    }

    /**
     * Check if the player has a neighbor to attack
     * @param player the player who want to attack
     * @return true if the player can attack, false else
     */
    public boolean canExecute(Player player){
        for (Land tile : player.getTiles()){
            for (Tile neighbor : this.board.getNeighbors(tile.getX(), tile.getY())){
                if (((Land) neighbor).getPlayer() != null &&  ((Land) neighbor).getPlayer() != player){
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Create the list with the tiles that the player can attack
     * @param player the player who attack
     * @return the list of the tiles the player can attack
     */
    private Map<Integer,Land> getAttackPossible(Player player){
        Map<Integer,Land> res = new HashMap<Integer,Land>();
        int i =0;
        for (Land tile : player.getTiles()){
            for (Tile neighbor : this.board.getNeighbors(tile.getX(), tile.getY())){
                if (((Land) neighbor).getPlayer() != null &&  ((Land) neighbor).getPlayer() != player){
                    res.put(i,(Land) neighbor);
                    i+=1;
                    
                }
            }
        }
        return res;
    }


    /**
     * Print all the tiles in the list with one number for the choice of the player
     * @param l the list of tiles
     */
    private void printOptions(Map<Integer,Land> l){
        for (Integer index : l.keySet()){
            System.out.println(index + " : " + l.get(index).toString());
        }
    }

    /**
     * roll the dice for a player for an attack
     * @param nbWarriors number of warriors of the player
     * @param secret_weapon number of secret weapon the player play
     * @return the result of the dice
     */
    private int rollDice(int nbWarriors, int secret_weapon){
        int nbRolls = secret_weapon;
        if (nbWarriors <= 3){
            nbRolls += 1;
        }
        else if (nbWarriors <= 7){
            nbRolls += 2;
        }
        else{
            nbRolls += 3;
        }
        int res = 0;
        for (int i = 0; i < nbRolls; i++){
            res += ALEA.nextInt(6) + 1;
        }
        return res;
    }

}
