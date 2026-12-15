package game;

import java.util.Optional;

/**
 * A class representing an exit, which is the door between two locations. An exit can be locked, requiring the correct
 * key to be used.
 *
 * @author Quang Tung Ta
 */
public class Exit {
    /**
     * The destination location of the exit.
     */
    private final Location destination;
    /**
     * The identifier of the key needed to unlock this exit.
     */
    private final String acceptedKey;
    /**
     * A boolean value indicating whether the exit is unlocked.
     */
    private boolean isUnlocked;

    /**
     * Constructs a new exit object to the specified destination location that does not require a key.
     *
     * @param destination The destination location.
     */
    public Exit(Location destination) {
        this.destination = destination;
        isUnlocked = true;
        acceptedKey = "";
    }

    /**
     * Constructs a new exit object to the specified destination location that requires the specified key.
     *
     * @param destination The destination location.
     * @param acceptedKey The identifier of the key needed to unlock the exit.
     */
    public Exit(Location destination, String acceptedKey) {
        this.destination = destination;
        isUnlocked = false;
        this.acceptedKey = acceptedKey;
    }

    /**
     * Returns a boolean value indicating whether this exit leads to the destination location with the specified
     * identifier.
     *
     * @param destinationIdentifier The destination's identifier.
     * @return A boolean value indicating whether this exit leads to the destination.
     */
    public boolean leadsTo(String destinationIdentifier) {
        return destination.getIdentifier().equalsIgnoreCase(destinationIdentifier);
    }

    /**
     * Unlocks the exit with the provided key.
     *
     * @param key The item that acts as the key.
     * @return The status of unlocking the exit.
     */
    public UnlockExitStatus unlock(Item key) {
        if (isUnlocked) {
            return UnlockExitStatus.ALREADY_UNLOCKED;
        } else if (acceptedKey.equalsIgnoreCase(key.identifier())) {
            isUnlocked = true;
            return UnlockExitStatus.SUCCESS;
        } else {
            return UnlockExitStatus.INCORRECT_KEY;
        }
    }

    /**
     * Returns the destination location if the exit is unlocked.
     *
     * @return The destination location, wrapped inside an <code>Optional</code>.
     */
    public Optional<Location> getLocationIfUnlocked() {
        if (isUnlocked) {
            return Optional.of(destination);
        }
        return Optional.empty();
    }

    /**
     * Returns the identifier of the key needed to unlock the exit. If no key is needed, the output is an empty string.
     *
     * @return The accepted key's identifier as a string.
     */
    public String getAcceptedKey() {
        return acceptedKey;
    }

    /**
     * Returns the identifier of the destination.
     * @return The destination's identifier as a string.
     */
    public String getDestinationIdentifier() {
        return destination.getIdentifier();
    }
}
