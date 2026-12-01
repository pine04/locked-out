package game;

/**
 * An enum containing the different possible outcomes of getting a destination location.
 *
 * @author Quang Tung Ta
 */
public enum GetDestinationStatus {
    /**
     * The location can be successfully obtained.
     */
    SUCCESS,
    /**
     * The exit to the location is locked and the location cannot be obtained.
     */
    EXIT_LOCKED,
    /**
     * The location does not exist or is not accessible from the current location.
     */
    NONEXISTENT_DESTINATION
}
