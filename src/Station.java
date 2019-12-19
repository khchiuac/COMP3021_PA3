/**
 *
 * Class implement Station, a subclass of Cell.
 * @author CHIU Ka Ho
 *
 */

public class Station extends Cell {
    // TODO
    private int providedBalls;

    /**
     * Constructor for Station.
     * @param row The row where the Station is in.
     * @param col The col where the Station is in.
     */
    public Station(int row, int col) {
        super(row, col);
    }

    /**
     * Getter function for providedBalls in the Station.
     * @return The number of Balls provided in the Station.
     */
    public final int getProvidedBalls() {
        return providedBalls;
    }

    /**
     * Setter function for providedBalls in the Station.
     * @param providedBalls The number of Balls provided in the Station.
     */
    public final void setProvidedBalls(int providedBalls) {
        this.providedBalls = providedBalls;
    }
}
