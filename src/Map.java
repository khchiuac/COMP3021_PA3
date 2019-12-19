import java.util.ArrayList;
import java.util.List;

/**
 *
 * Class implement Map, i.e. the map where the game is played.
 * @author CHIU Ka Ho
 *
 */

public class Map {
    // TODO
    private int numRows = 0;
    private int numCols = 0;
    private List<Pokemon> PokemonList;
    private List<Station> StationList;
    private int numPokemon = -1;
    private int numStation = -1;
    private Cell startCell = null;
    private Cell endCell = null;
    private Cell[][] allCells = null;

    /**
     * Constructor for Map.
     * @param numRows Number of rows in the Map.
     * @param numCols Number of cols in the Map.
     *
     */
    public Map(int numRows, int numCols) {
        this.numRows = numRows;
        this.numCols = numCols;
        allCells = new Cell[numRows][numCols];
        PokemonList = new ArrayList<Pokemon>();
        StationList = new ArrayList<Station>();
    }

    /**
     * Getter function for the number of rows in the Map.
     * @return number of rows in the Map.
     */
    public int getNumRows() {
        return numRows;
    }

    /**
     * Getter function for the number of cols in the Map.
     * @return number of cols in the Map.
     */
    public int getNumCols() {
        return numCols;
    }

    /**
     * Getter function for the List of Pokemon in the Map.
     * @return The List of Pokemon in the Map.
     */
    public List<Pokemon> getPokemonList() {
        return PokemonList;
    }

    /**
     * Getter function for the List of Station in the Map.
     * @return The List of Station in the Map.
     */
    public List<Station> getStationList() {
        return StationList;
    }

    /**
     * Getter function for the Cell to start from in the Map.
     * @return The starting Cell in the Map.
     */
    public Cell getStartCell() {
        return startCell;
    }

    /**
     * Getter function for the Cell to end at in the Map.
     * @return The destination Cell in the Map.
     */
    public Cell getEndCell() {
        return endCell;
    }

    /**
     * Getter function for a Cell in the Map given the row and rol it is in.
     * @param row The row of the Cell.
     * @param col The col of the Cell.
     * @return The Cell indicated by the row and the col.
     */
    public Cell getCell (int row, int col) {
        return allCells[row][col];
    }

    /**
     * Setter function for the Cell to start from in the Map.
     * @param currentCell The starting Cell in the Map.
     */
    public void setStartCell(Cell currentCell) {
        allCells[currentCell.getRow()][currentCell.getCol()] = currentCell;
        startCell = new Cell(currentCell.getRow(), currentCell.getCol());
    }

    /**
     * Setter function for the Cell to end at in the Map.
     * @param currentCell  The destination Cell in the Map.
     */
    public void setEndCell(Cell currentCell) {
        allCells[currentCell.getRow()][currentCell.getCol()] = currentCell;
        endCell = new Cell(currentCell.getRow(), currentCell.getCol());
    }

    /**
     * Method for placing a Cell in the Map.
     * @param row The row we want the Cell to placed in.
     * @param col The col we want the Cell to be placed in.
     * @param currentCell The Cell we want to place in the Map.
     */
    public void placeCell(int row, int col, Cell currentCell) {
        allCells[row][col] = currentCell;
        if (currentCell instanceof Pokemon)
            PokemonList.add((Pokemon)currentCell);
        else if (currentCell instanceof Station)
            StationList.add((Station)currentCell);
    }

    /**
     * Method for counting the total number of Pokemon in the Map.
     * @return The total number of Pokemon.
     */
    public int countNumPokemon() {
        int count = 0;
        if (numPokemon < 0) {
            for (int i=0; i<numRows; ++i) {
                for (int j=0; j<numCols; ++j) {
                    if (allCells[i][j] instanceof Pokemon) ++count;
                }
            }
            numPokemon = count;
        }
        return numPokemon;
    }

    /**
     * Method for counting the total number of Station in the Map.
     * @return The total number of Station.
     */
    public int countNumStation() {
        int count = 0;
        if (numStation < 0) {
            for (int i=0; i<numRows; ++i) {
                for (int j=0; j<numCols; ++j) {
                    if (allCells[i][j] instanceof Station) ++count;
                }
            }
            numStation = count;
        }
        return numStation;
    }

    /**
     * Method for checking whether a position is inside the Map or not.
     * @param row The row of the position.
     * @param col The col of the position.
     * @return The boolean value representing whether the position is in the Map or not.
     */
    public boolean notInsideMap(int row, int col) {
        return (row<0 || row>=numRows || col<0 || col>=numCols);
    }
}
