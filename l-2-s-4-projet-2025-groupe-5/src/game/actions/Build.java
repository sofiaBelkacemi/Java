package game.actions;
import game.player.*;
import game.Ressources;
import game.tile.*;

import java.util.*;

import game.board.*;
import game.io.Input;

/**
 * Public class for Build
 */
public abstract class Build extends Actions {
    protected Board board;
    protected boolean random;
    private static final Random ALEA = new Random();
    public boolean global;

    /**
     * Creates a new Build action
     * @param name name of the action
     * @param description the descriiption of the action   
     * @param board board given
     * @param random a parameter that allows the computer to play , if set to true , coordinates given by the super.input() method are random .
     * @param global allows the player to place anywhere on the map , even if they don't own an harbor

     */
    public Build(String name,String description ,Board board,boolean random,boolean global) {
        super(name,description);
        this.board = board;
        this.random = random;
        this.global = global;
    }

    /**
     * Getter for board
     * @return board attribute
     */
    public Board getBoard() {
        return this.board;
    }

    /**
     * Returns the couple of coordinates corresponding to where the player wants to build
     * @param player player who wants to build
     * @param isHarbor boolean equal to true if the building is a harbor , in this case , we can only place near the sea .
     * @param name the name of the building , only used to print
     * @return the couple of coordinates corresponding to where the player wants to build
     */
    public int[] getCoordsBuild(Player player , boolean isHarbor,String name) {
        HashMap<Integer,Land>  tiles = this.getMap(player);
        ArrayList<int[]> coords = new ArrayList<int[]>();
        HashMap<LandType,ArrayList<int[]>> ma = new HashMap<LandType,ArrayList<int[]>>();

        // On ajoute les couples de coordonnées dans une HashMap pour faciliter la vérification d'existence de la tuile lors de la demande de coordonnées au joueur
        System.out.println("Tiles available to build " + name + " :");
        if (isHarbor) {
            for (int i : tiles.keySet()) {
                int[] couple = new int[2];
                couple[0] = tiles.get(i).getX();
                couple[1] = tiles.get(i).getY();
                if (this.getBoard().isNeighborOfSea(couple[0], couple[1])) {
                    coords.add(couple);
                    if (!ma.containsKey(tiles.get(i).getType())) {
                        ma.put(tiles.get(i).getType(),new ArrayList<int[]>());
                    }
                    ma.get(tiles.get(i).getType()).add(couple);
                }
            }
        }
        else {
            for (int i : tiles.keySet()) {
                int[] couple = new int[2];
                couple[0] = tiles.get(i).getX();
                couple[1] = tiles.get(i).getY();
                coords.add(couple);
                if (!ma.containsKey(tiles.get(i).getType())) {
                    ma.put(tiles.get(i).getType(),new ArrayList<int[]>());
                }
                ma.get(tiles.get(i).getType()).add(couple);
            }
        }

        for (LandType lt : ma.keySet()) {
            System.out.print("Type : " + lt.name());
            for (int[] cpl : ma.get(lt)) {
                System.out.print(" [ Line : " + cpl[0] + " | Column " + cpl[1] + " ] ");
            }
            System.out.println("");
        }

        // Renvoi du couple de coordonnées
        return this.input(coords);
    }

    /**
     * Returns the couple of coordinates corresponding to where the player wants to upgrade
     * @param player player who wants to upgrade
     * @param name the name of the building to upgrade , to only get the tiles where said type of building is placed
     * @return the couple of coordinates corresponding to where the player wants to upgrade
     */
    public int[] getCoordsUpgrade(Player player,String name) {
        ArrayList<int[]> coords = new ArrayList<int[]>();
        HashMap<LandType,ArrayList<int[]>> ma = new HashMap<LandType,ArrayList<int[]>>();

        // On ajoute les couples de coordonnées dans une HashMap pour faciliter la vérification d'existence de la tuile lors de la demande de coordonnées au joueur
        System.out.println("Tiles available for " + name + " upgrade : ");
        for (Land tile : player.getTiles()) {
            if (tile.getBuilding() != null && tile.getBuilding().getName() == name) {
                int[] couple = new int[2];
                couple[0] = tile.getX();
                couple[1] = tile.getY();
                coords.add(couple);
                if (!ma.containsKey(tile.getType())) {
                    ma.put(tile.getType(),new ArrayList<int[]>());
                }
                ma.get(tile.getType()).add(couple);
            }
        }

        for (LandType lt : ma.keySet()) {
            System.out.print("Type : " + lt.name());
            for (int[] cpl : ma.get(lt)) {
                System.out.print(" [ Line : " + cpl[0] + " | Column " + cpl[1] + " ] ");
            }
            System.out.println("");
        }

        // Renvoi du couple de coordonnées
        return this.input(coords);
    }

    /**
     * Returns the couple of coordinates where the player wants to destroy one of their buildings
     * @param player the player that wants to destroy
     * @return the couple of coordinates
     */
    public int[] getCoordsDestroy(Player player) {
        ArrayList<int[]> coords = new ArrayList<int[]>();
        HashMap<LandType,ArrayList<int[]>> ma = new HashMap<LandType,ArrayList<int[]>>();

        System.out.println("Tiles available to destroy : ");
        for (Land l : player.getTiles()) {
            int[] couple = new int[2];
            couple[0] = l.getX();
            couple[1] = l.getY();
            coords.add(couple);
            if (!ma.containsKey(l.getType())) {
                ma.put(l.getType(),new ArrayList<int[]>());
            }
            ma.get(l.getType()).add(couple);
        }

        for (LandType lt : ma.keySet()) {
            System.out.print("Type : " + lt.name());
            for (int[] cpl : ma.get(lt)) {
                System.out.print(" [ Line : " + cpl[0] + " | Column " + cpl[1] + " ] ");
            }
            System.out.println("");
        }

        return this.input(coords);
    }

    /**
     * Takes two inputs of integers and checks their validity
     * @param coords an arrayList of possible coords
     * @return the couple of given valid integers
     */
    public int[] input(ArrayList<int[]> coords) {
        int[] couple = new int[2];

        if (this.random) {
            int i = coords.size();
            Iterator<int[]> it = coords.iterator();
            int j = 0;
            int bound = ALEA.nextInt(i);

            while (j < bound) {
                it.next();
                j += 1;
            }
            return it.next();
        }

        // Tant que les coordonnées ne sont pas valides , on demande deux entiers , ligne et colonne
        boolean ok = false;
        while (!ok) {
            boolean inList = false;
            try{  
                System.out.println("Choose a row");
                couple[0] = Input.readInt();
                System.out.println("Choose a column");
                couple[1] = Input.readInt();

                // Compare chaque élément de la liste coords avec le couple donné
                for (int[] cpl : coords) {
                    if (Arrays.equals(cpl,couple)) {
                        inList = true;
                    }
                }

                // Si les coordonnées fournies ne mènent pas en dehors du tableau et , si le couple est présent dans la HashMap du dessus , alors on arrête la demande
                if(!board.outOfBounds(couple[0], couple[1]) && inList){
                    ok = true;
                }
                else {
                    System.out.println("wrong input : please give a valid position");
                }
            }
            catch (java.io.IOException e) {   
                ok = false; 
                System.out.println("wrong input : please give an int");
                }
            }

        return couple;
    }

    /**
     * Checks if the player can build or not
     * @param player player to check
     * @param ressourcesC ressources needed to build
     * @param isUpgrade boolean allows the player to upgrade a building even if there are no tiles left to put a building
     * @return boolean equal to true if he can build
     */
    public boolean canExecute(Player player,HashMap<Ressources,Integer> ressourcesC,boolean isUpgrade) {
        HashMap<Ressources,Integer> ressourcesP = player.getRessources();
        boolean res = true;
        // Le paramètre isUpgrade permet d'améliorer un bâtiment même si le joueur n'a plus de cases sur lesquelles placer un nouveau bâtiment
        boolean res2 = !this.getMap(player).isEmpty() || isUpgrade;

        for (Ressources ressource : ressourcesC.keySet()) {
            res = res && ressourcesP.containsKey(ressource) && ressourcesP.get(ressource) >= ressourcesC.get(ressource);
        }

        return res && res2;
    }

    /**
     * Returns the map of tiles available to the player
     * @param player player
     * @return the map of tiles available to the player
     */
    public HashMap<Integer,Land> getMap(Player player) {
        HashMap<Integer,Land> tiles = new HashMap<Integer,Land>();
        int i = 0;
        // Si le joueur a un port , on met toutes les tuiles non mer qui n'ont pas été occupées
        if (player.hasHarbor() || this.global) {
            for (Tile t[] : this.board.getBoard()) {
                for (Tile l : t) {
                    if (!(l instanceof Sea) && !((Land)l).hasPlayer()) {
                        tiles.put(i,(Land)l);
                        i++;
                    }
                }
            }
        }

        else {
            Map<Integer,ArrayList<Land>> islands = this.board.getIslands();
            ArrayList<Integer> idA = new ArrayList<Integer>();

            // Liste des id des tuiles occupées par le joueur
            for (Tile t : player.getTiles()) {
                Integer id = ((Land)t).getIdIsland();
                if (!idA.contains(id)) {
                    idA.add(id);
                }
            }

            // Récupèration des tuiles disponibles sur les îles sur lesquelles le joueur est implanté
            for (int j : idA) {
                for (Land t : islands.get(j)) {
                    if (!t.hasPlayer()) {
                        tiles.put(i,t);
                        i++;
                    }
                }
            }
        }

        return tiles;
    }

    /**
     * Abstract method execute
     * @param player player that wants to build
     */
    public void execute(Player player){
        super.execute(player);
    }
}