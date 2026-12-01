package game;

/**
 * An abstract class representing a level. A level has initialization code that constructs a player object and builds
 * the game world, including the locations, items, characters, and fixtures.
 *
 * @author Quang Tung Ta
 */
public abstract class Level {
    /**
     * A boolean flag indicating whether the level has been won.
     */
    protected boolean hasWon;
    /**
     * The player object associated with this level.
     */
    protected Player player;

    /**
     * Constructs a new level object.
     */
    public Level() {
        hasWon = false;
    }

    /**
     * Initializes the level, including the player object, locations, items, characters, and fixtures. The player must
     * be given a starting location and an inventory. All locations should be connected (meaning it should always be
     * possible to go from one location to another) and items, characters, and fixtures should be put in the correct
     * locations.
     * <p>
     * A level object does not hold any references to its locations, items, characters, or fixtures. Instead, it only
     * holds a single reference to the player object. Because the player has a starting location and this location is
     * connected (either directly or indirectly) to all other locations, these location objects are not garbage
     * collected. Similarly, because items, characters, and fixtures are referenced by their locations, they too are not
     * garbage collected.
     */
    public abstract void initializeLevel();

    /**
     * Runs some side effect when the level begins, for example by printing some introductory text.
     */
    public abstract void start();

    /**
     * Wins the level. This method should be called to end the level when some win condition is achieved.
     */
    protected void win() {
        hasWon = true;
    }

    /**
     * Returns the player object associated with the level.
     *
     * @return A player object.
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Returns a boolean value indicating whether the level has been won.
     *
     * @return A boolean value.
     */
    public boolean hasWon() {
        return hasWon;
    }
}
