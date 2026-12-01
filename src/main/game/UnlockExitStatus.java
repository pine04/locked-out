package game;

/**
 * An enum containing the different possible outcomes of unlocking an exit.
 *
 * @author Quang Tung Ta
 */
public enum UnlockExitStatus {
    /**
     * The exit is successfully unlocked and the destination location is accessible.
     */
    SUCCESS,
    /**
     * The exit is already unlocked.
     */
    ALREADY_UNLOCKED,
    /**
     * The wrong key was used and the exit remains locked.
     */
    INCORRECT_KEY,
    /**
     * The exit to the specified destination does not exist.
     */
    NONEXISTENT_DESTINATION
}
