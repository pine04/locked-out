package game;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * A class representing a location in the game. A location can contain items, characters, and fixtures that the player
 * can interact with. It also contains one or more exits to other locations.
 *
 * @author Quang Tung Ta, Abdullah Sajid
 */
public class Location {
    /**
     * The location's identifier.
     */
    private final String identifier;
    /**
     * The location's description.
     */
    private final String description;
    /**
     * The list of items available to pick up at the location.
     */
    private final List<Item> items = new ArrayList<>();
    /**
     * The list of characters at the location.
     */
    private final List<Character> characters = new ArrayList<>();
    /**
     * The list of fixtures at the location.
     */
    private final List<Fixture> fixtures = new ArrayList<>();
    /**
     * The list of exits to other locations.
     */
    private final List<Exit> exits = new ArrayList<>();

    /**
     * Constructs a new location object with the provided identifier and description.
     *
     * @param identifier  The location's identifier.
     * @param description The location's description.
     */
    public Location(String identifier, String description) {
        this.identifier = identifier;
        this.description = description;
    }

    /**
     * Connects the provided locations by adding to each of them an exit that links to the other location. The exits are
     * unlocked.
     *
     * @param origin      The origin location.
     * @param destination The destination location.
     */
    public static void connect(Location origin, Location destination) {
        origin.exits.add(new Exit(destination));
        destination.exits.add(new Exit(origin));
    }

    /**
     * Connects the provided locations by adding to each of them an exit that links to the other location. The exits are
     * locked and can be opened with a key having the provided key identifier.
     *
     * @param origin      The origin location.
     * @param destination The destination location.
     * @param acceptedKey The identifier of the accepted key.
     */
    public static void connect(Location origin, Location destination, String acceptedKey) {
        origin.exits.add(new Exit(destination, acceptedKey));
        destination.exits.add(new Exit(origin, acceptedKey));
    }

    /**
     * Returns a description of the location, including what items, characters, fixtures, and exits are available.
     *
     * @return The location's description as a string.
     */
    public String describe() {
        StringBuilder sb = new StringBuilder();
        sb.append(description).append("\n\n");
        if (!items.isEmpty()) {
            sb.append("You see these items: ");
            sb.append(items.stream().map(Item::identifier).collect(Collectors.joining(", "))).append("\n");
        }
        if (!characters.isEmpty()) {
            sb.append("You see these people: ");
            sb.append(characters.stream().map(Character::getIdentifier).collect(Collectors.joining(", "))).append("\n");
        }
        if (!fixtures.isEmpty()) {
            sb.append("This location has these fixtures: ");
            sb.append(fixtures.stream().map(Fixture::getIdentifier).collect(Collectors.joining(", "))).append("\n");
        }
        sb.append("This location has exits to: ");
        sb.append(exits.stream().map(Exit::getDestinationIdentifier).collect(Collectors.joining(", "))).append("\n");
        if (items.isEmpty() && characters.isEmpty() && fixtures.isEmpty()) {
            sb.append("There is nothing else here.\n");
        }
        return sb.toString();
    }

    /**
     * Adds an item to this location.
     *
     * @param item The item to add.
     * @return This location object, useful for chaining operations.
     */
    public Location addItem(Item item) {
        this.items.add(item);
        return this;
    }

    /**
     * Returns an item at this location that has the provided identifier.
     *
     * @param identifier The item's identifier.
     * @return The item with the provided identifier, wrapped inside an <code>Optional</code>.
     */
    public Optional<Item> getItem(String identifier) {
        for (Item item : items) {
            if (item.identifier().equalsIgnoreCase(identifier)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    /**
     * Removes an item from this location.
     *
     * @param item The item to remove.
     */
    public void removeItem(Item item) {
        items.remove(item);
    }

    /**
     * Adds a character to the location.
     *
     * @param character The character to add.
     * @return This location object, useful for chaining operations.
     */
    public Location addCharacter(Character character) {
        characters.add(character);
        return this;
    }

    /**
     * Gets the character with the provided identifier.
     *
     * @param identifier The character's identifier.
     * @return The character with the given identifier, wrapped inside an <code>Optional</code>.
     */
    public Optional<Character> getCharacter(String identifier) {
        return characters.stream()
                .filter(character -> character.getIdentifier().equalsIgnoreCase(identifier))
                .findFirst();
    }

    /**
     * Adds a fixture to the location.
     *
     * @param fixture The fixture to add.
     * @return This location object, useful for chaining operations.
     */
    public Location addFixture(Fixture fixture) {
        fixtures.add(fixture);
        return this;
    }

    /**
     * Gets the fixture with the provided identifier.
     *
     * @param identifier The fixture's identifier.
     * @return The fixture with the given identifier, wrapped inside an <code>Optional</code>.
     */
    public Optional<Fixture> getFixture(String identifier) {
        return fixtures.stream().filter(fixture -> fixture.getIdentifier().equalsIgnoreCase(identifier)).findFirst();
    }

    /**
     * Gets a destination connected to this location, if the exit to it is unlocked.
     *
     * @param identifier The destination location's identifier.
     * @return A <code>GetDestinationResult</code> object representing the outcome of the operation.
     */
    public GetDestinationResult getDestination(String identifier) {
        Optional<Exit> exitOpt = exits.stream().filter(exit -> exit.leadsTo(identifier)).findFirst();
        if (exitOpt.isEmpty()) {
            return new GetDestinationResult(GetDestinationStatus.NONEXISTENT_DESTINATION, Optional.empty(), "");
        }

        Exit exit = exitOpt.get();
        Optional<Location> destinationLocation = exit.getLocationIfUnlocked();
        if (destinationLocation.isEmpty()) {
            return new GetDestinationResult(GetDestinationStatus.EXIT_LOCKED, destinationLocation,
                                            exit.getAcceptedKey());
        }
        return new GetDestinationResult(GetDestinationStatus.SUCCESS, destinationLocation, "");
    }

    /**
     * Unlocks the exit to the location with the provided identifier using the provided key item.
     *
     * @param locationIdentifier The target location's identifier.
     * @param key                The item that serves as the key.
     * @return The status of the unlock operation.
     */
    public UnlockExitStatus unlockExit(String locationIdentifier, Item key) {
        Optional<Exit> exitOpt = exits.stream().filter(exit -> exit.leadsTo(locationIdentifier)).findFirst();
        if (exitOpt.isEmpty()) {
            return UnlockExitStatus.NONEXISTENT_DESTINATION;
        }
        UnlockExitStatus status = exitOpt.get().unlock(key);
        if (status == UnlockExitStatus.SUCCESS) {
            exitOpt.get().getLocationIfUnlocked().ifPresent(location -> location.unlockExit(identifier, key));
        }
        return status;
    }

    /**
     * Returns the identifier of this location.
     *
     * @return The location's identifier as a string.
     */
    public String getIdentifier() {
        return identifier;
    }
}
