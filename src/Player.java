import java.util.*;

/**
 *
 * Class implement Player, i.e. the player in the game.
 * @author CHIU Ka Ho
 *
 */

public class Player {
    // TODO
    private Cell currentCell;
    private List<Cell> passedCells;
    private List<Integer> action;
    private int numBalls;
    private HashSet<Pokemon> caughtPokemon;
    private HashMap<Pokemon, Integer> allPokemon;
    private HashSet<Station> passedStation;
    private HashMap<String, HashSet<String>> mapForEnd;
    private int maxCombatPower;

    /**
     * Constructor for Player.
     * @param anotherPlayer The other Player we reference to when constructing the Player.
     */
    public Player(Player anotherPlayer) {
        currentCell = new Cell(anotherPlayer.currentCell);
        passedCells = new ArrayList<Cell>(anotherPlayer.passedCells);
        action = new ArrayList<Integer>(anotherPlayer.action);
        numBalls = anotherPlayer.numBalls;
        caughtPokemon = new HashSet<Pokemon>(anotherPlayer.caughtPokemon);
        allPokemon = new HashMap<Pokemon, Integer>(anotherPlayer.allPokemon);
        passedStation = new HashSet<Station>(anotherPlayer.passedStation);
        mapForEnd = new HashMap<String, HashSet<String>>(anotherPlayer.mapForEnd);
        maxCombatPower = anotherPlayer.getMaxCombatPower();
    }

    /**
     * Constructor for player.
     * @param currentCell The currentCell that the Player is in.
     */
    public Player(Cell currentCell) {
        this.currentCell = new Cell(currentCell.getRow(), currentCell.getCol());
        passedCells = new ArrayList<Cell>();
        action = new ArrayList<Integer>();
        numBalls = 0;
        caughtPokemon = new HashSet<Pokemon>();
        allPokemon = new HashMap<Pokemon, Integer>();
        passedStation = new HashSet<Station>();
        mapForEnd = new HashMap<String, HashSet<String>>();
        maxCombatPower = 0;
    }

    /**
     * Getter function for passedCells for the Player.
     * @return The List of Cell passed by the Player.
     */
    public final List<Cell> getPassedCells() {
        return passedCells;
    }

    /**
     * Getter function for the number of balls owned by the Player.
     * @return Number of balls owned by the Player.
     */
    public int getNumBalls() {
        return numBalls;
    }

    /**
     * Getter function for the number of Pokemon caught by the Player.
     * @return Number of Pokemon caught by the Player.
     */
    public int getNumCaughtPokemon() {
        return caughtPokemon.size();
    }

    /**
     * Getter function for maximum combat power among Pokemon caught by the Player.
     * @return Maximum combat power among Pokemon caught by the Player.
     */
    public int getMaxCombatPower() {
        Iterator<Pokemon> it = caughtPokemon.iterator();
        while (it.hasNext()) {
            Pokemon currentPokemon = it.next();
            if (currentPokemon.getCombatPower()>maxCombatPower)
                maxCombatPower = currentPokemon.getCombatPower();
        }
        return maxCombatPower;
    }

    /**
     * Getter function for number of different types of Pokemon caught by the Player.
     * @return Number of different types of Pokemon caught by the Player.
     */
    public int getNumCaughtPokemonTypes() {
        HashSet<String> typeSet = new HashSet<>();
        for (Pokemon currentPokemon : caughtPokemon)
            typeSet.add(currentPokemon.getType());
        return typeSet.size();
    }

    /**
     * Getter function for all different types of Pokemon caught by the Player.
     * @return All different types of Pokemon caught by the Player.
     */
    public HashSet<String> getCaughtPokemonTypes() {
        HashSet<String> typeSet = new HashSet<>();
        for (Pokemon currentPokemon : caughtPokemon)
            typeSet.add(currentPokemon.getType());
        return typeSet;
    }

    /**
     * Getter function for score obtained by the Player.
     * @return Evaluation of the score function for the Player.
     */
    public int getScore() {
        HashSet<String> nameSet = new HashSet<String>();
        maxCombatPower = 0;
        for (Pokemon currentPokemon : caughtPokemon) {
            nameSet.add(currentPokemon.getName());
            if (currentPokemon.getCombatPower() > maxCombatPower)
                maxCombatPower = currentPokemon.getCombatPower();
        }
        return numBalls+5*getNumCaughtPokemon()+10*nameSet.size()+maxCombatPower-(passedCells.size()-1);
    }

    /**
     * Get the String representation for Pokemon caught and Station passed by the Player.
     * @return String representation for Pokemon caught and Station passed by the Player.
     */
    public String getCaughtPokemonAndPassedStation() {
        StringBuilder str = new StringBuilder();
        ArrayList<Cell> cellList = new ArrayList<Cell>();
        cellList.addAll(caughtPokemon);
        cellList.addAll(passedStation);
        Collections.sort(cellList);
        for (Cell currentCell : cellList)
            str.append(currentCell.toString());
        return str.toString();
    }

    /**
     * Method for determine whether the Player has passed a Station or not.
     * @param currentStation The Station we want to check.
     * @return Boolean value indicating whether the Player has passed the Station.
     */
    public boolean getStationVisited(Station currentStation) {
        return passedStation.contains(currentStation);
    }

    /**
     * Method for determine whether the Player has caught a Pokemon or not.
     * @param currentPokemon The Pokemon we want to check.
     * @return Boolean value indicating whether the Player has caught a Pokemon.
     */
    public boolean getPokemonCaught(Pokemon currentPokemon) {
        return caughtPokemon.contains(currentPokemon);
    }

    /**
     * Method for checking whether the way to get to a Cell contain one situation.
     * @param cell The Cell we want to check.
     * @param situation The situation we want to check, usually just given by the getCaughtPokemonAndPassedStation function returning String we have before.
     * @return Boolean value indicating whether the way to get to a Cell contain one situation.
     */
    public boolean endPointContainsPokemonAndStation(Cell cell, String situation) {
        return (mapForEnd.containsKey(cell.toString()) && mapForEnd.get(cell.toString()).contains(situation));
    }

    /**
     * Method for adding a situation to the way to get to a Cell.
     * @param cell The Cell we want to add to.
     * @param situation The situation we want to add, usually just given by the getCaughtPokemonAndPassedStation function returning String we have before.
     */
    public final void addInSituationForEnd(Cell cell, String situation) {
        if (!mapForEnd.containsKey(cell.toString()))
            mapForEnd.put(cell.toString(), new HashSet<String>());
        mapForEnd.get(cell.toString()).add(situation);
    }

    /**
     * Method for deleting a situation from the way to get to a Cell.
     * @param cell The Cell we want to delete from.
     * @param situation The situation we want to delete, usually just given by the getCaughtPokemonAndPassedStation function returning String we have before.
     */
    public final void deleteSituationForEnd(Cell cell, String situation) {
        if (mapForEnd.containsKey(cell.toString()))
            mapForEnd.get(cell.toString()).remove(situation);
    }

    /**
     * Method for help to user to go pass a Cell.
     * @param currentCell The Cell we want to pass.
     * @return Whether the Cell passed by the player has Pokemon already caught.
     */
    public final boolean passCell(Cell currentCell) {
        passedCells.add(currentCell);
        int actionIndex = 0;
        if (currentCell instanceof Station && (!getStationVisited((Station)currentCell))) {
            numBalls += ((Station)currentCell).getProvidedBalls();
            passedStation.add((Station)currentCell);
            actionIndex = 3;
        }
        else if (currentCell instanceof Pokemon && (!getPokemonCaught((Pokemon)currentCell))) {
            Pokemon currentPokemon = (Pokemon)currentCell;
            if (numBalls >= currentPokemon.getRequiredBallsToCatch()) {
                numBalls -= currentPokemon.getRequiredBallsToCatch();
                caughtPokemon.add(currentPokemon);
                actionIndex = 2;
                if (allPokemon.containsKey(currentPokemon)) {
                    actionIndex = -allPokemon.get(currentPokemon);
                    allPokemon.remove(currentPokemon);
                }
            }
            else {
                actionIndex = 0;
                if (allPokemon.containsKey(currentPokemon))
                    actionIndex = allPokemon.get(currentPokemon);
                allPokemon.put(currentPokemon, actionIndex+1);
                actionIndex = 1;
            }
        }
        action.add(actionIndex);
        return (!(actionIndex<2 && actionIndex>=0));
    }

    /**
     * Method for initialize a Cell passed by the player.
     * Useful for trace back the path and update for better path.
     */
    public final void reInitialize() {
        int value;
        Cell currentCell = passedCells.get(passedCells.size()-1);
        passedCells.remove(passedCells.size()-1);
        int actionIndex = action.get(action.size()-1);
        action.remove(action.size()-1);
        if (actionIndex==1 && currentCell instanceof Pokemon) {
            Pokemon currentPokemon = (Pokemon)currentCell;
            if (!allPokemon.containsKey(currentPokemon))
                return;
            value = allPokemon.get(currentPokemon);
            if (--value==0) {
                allPokemon.remove(currentPokemon);
                return;
            }
            if (value > 0)
                allPokemon.put(currentPokemon, value);
            return;
        }
        if (actionIndex==3 && currentCell instanceof Station) {
            Station currentStation = (Station)currentCell;
            passedStation.remove(currentStation);
            numBalls -= currentStation.getProvidedBalls();
        }
        if (actionIndex==2 && currentCell instanceof Pokemon) {
            Pokemon currentPokemon = (Pokemon)currentCell;
            numBalls += currentPokemon.getRequiredBallsToCatch();
            caughtPokemon.remove(currentPokemon);
        }
        if (actionIndex<0 && currentCell instanceof Pokemon) {
            Pokemon currentPokemon = (Pokemon)currentCell;
            numBalls += currentPokemon.getRequiredBallsToCatch();
            caughtPokemon.remove(currentPokemon);
            allPokemon.put(currentPokemon, -actionIndex);
        }
    }

    /**
     * Method for determining whether there are still Pokemon left uncaught in the Map.
     * @return Boolean value indicating whether there are still Pokemon left uncaught in the Map.
     */
    public boolean getIsPokemonLeft() {
        return (allPokemon.size()>0);
    }
}
