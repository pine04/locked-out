package game;

import java.util.Optional;

/**
 * A record representing the result of getting a destination location. It includes the status, the optional destination
 * location, and the key to unlock that destination if it is locked.
 *
 * @param status      The status of getting the destination.
 * @param location    The destination location (wrapped in an <code>Optional</code>).
 * @param requiredKey The identifier of the required key, if the destination is locked.
 * @author Quang Tung Ta
 */
public record GetDestinationResult(GetDestinationStatus status, Optional<Location> location, String requiredKey) {}
