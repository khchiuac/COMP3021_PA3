/**
 *
 * Class implement Pokemon, a subclass of Cell.
 * @author CHIU Ka Ho
 *
 */

public class Pokemon extends Cell {
    // TODO
    private String name;
    private String type;
    private int combatPower;
    private int requiredBallsToCatch;

    /**
     * Constructor for Pokemon.
     * @param row The row where the Pokemon is in.
     * @param col The col where the Pokemon is in.
     */
    public Pokemon(int row, int col) {
        super(row, col);
    }

    /**
     * Getter function for the name of the Pokemon.
     * @return The name of the Pokemon.
     */
    public final String getName() {
        return name;
    }

    /**
     * Getter function for the type of the Pokemon.
     * @return The type of the Pokemon.
     */
    public final String getType() {
        return type;
    }

    /**
     * Getter function for the combat power of the Pokemon.
     * @return The combat power of the Pokemon.
     */
    public final int getCombatPower() {
        return combatPower;
    }

    /**
     * Getter function for the require balls needed to catch the Pokemon.
     * @return The number of balls needed to catch the Pokemon.
     */
    public final int getRequiredBallsToCatch() {
        return requiredBallsToCatch;
    }

    /**
     * Setter function for the name of the Pokemon.
     * @param name The name of the Pokemon.
     */
    public final void setName(String name) {
        this.name = name;
    }

    /**
     * Setter function for the type of the Pokemon.
     * @param type The type of the Pokemon.
     */
    public final void setType(String type) {
        this.type = type;
    }

    /**
     * Setter function for the combat power of the Pokemon.
     * @param combatPower The combat power of the Pokemon.
     */
    public final void setCombatPower(int combatPower) {
        this.combatPower = combatPower;
    }

    /**
     * Setter function for the require balls needed to catch the Pokemon.
     * @param requiredBallsToCatch The number of balls needed to catch the Pokemon.
     */
    public final void setRequiredBallsToCatch(int requiredBallsToCatch) {
        this.requiredBallsToCatch = requiredBallsToCatch;
    }
}
