/**
 *
 * Class implement Cell.
 * This is the super class for EmptyCell, WallCell, Pokemon and Station.
 * @author CHIU Ka Ho
 *
 */

public class Cell implements Comparable<Cell> {
    // TODO
    private int row = 0;
    private int col = 0;

    /**
     * Dummy default constructor for Cell.
     * Nothing actually done by this constructor.
     */
    public Cell() {
        // dummy default constructor
    }

    /**
     * Constructor for Cell.
     * @param row The row where the Cell is in.
     * @param col The col where the Cell is in.
     */
    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
    }

    /**
     * Constructor for Cell.
     * @param anotherCell Another Cell that is used for reference in the construction of the Cell.
     */
    public Cell(Cell anotherCell) {
        row = anotherCell.row;
        col = anotherCell.col;
    }

    /**
     * Getter function for row.
     * @return The row where the Cell is in.
     */
    public int getRow() {
        return row;
    }

    /**
     * Getter function for col.
     * @return The col where the Cell is in.
     */
    public int getCol() {
        return col;
    }

    /**
     * Equals method for two Cells.
     * @return Where the two Cell are equal regarding their row and col.
     */
    @Override
    public boolean equals(Object obj) {
        if (this==obj) return true;
        else if (!(obj instanceof Cell)) return false;
        else return ((row==((Cell)obj).row) && (col==((Cell)obj).col));
    }

    /**
     * Method for getting hash code for the Cell.
     * Implemented just because we need it if we override equals() method.
     * @return The hash code of a Cell base on its row and col.
     */
    @Override
    public int hashCode() {
        return (100*(row+100)+col);
    }

    /**
     * CompareTo method for comparing tow Cells.
     * Implemented just because we have implemented the Comparable Interface.
     * @return The comparison result of two Cells based on their row and col.
     */
    @Override
    public final int compareTo(Cell anotherCell) {
        return (Math.abs(row-anotherCell.row)+Math.abs(col-anotherCell.col));
    }

    /**
     * ToString() method for the Cell.
     * @return The string representation based on row and col of the Cell.
     */
    @Override
    public String toString() {
        return "<" + row + "," + col + ">";
    }
}
