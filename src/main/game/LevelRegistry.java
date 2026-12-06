package game;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * A class representing a registry of levels that can be played in the game.
 *
 * @author Quang Tung Ta
 */
public class LevelRegistry {
    /**
     * A map mapping a level's identifier to a function that creates a new instance of it.
     */
    private final Map<String, Supplier<Level>> levelSuppliers;
    /**
     * A map mapping a level's identifier to its description.
     */
    private final Map<String, String> levelDescriptions;

    /**
     * Constructs a new level registry.
     */
    public LevelRegistry() {
        levelSuppliers = new HashMap<>();
        levelDescriptions = new HashMap<>();
    }

    /**
     * Registers a level with the registry.
     *
     * @param identifier    The level's identifier.
     * @param levelSupplier The level's supplier function.
     * @param description   The level's description.
     */
    public void registerLevel(String identifier, Supplier<Level> levelSupplier, String description) {
        levelSuppliers.put(identifier.toLowerCase(), levelSupplier);
        levelDescriptions.put(identifier.toLowerCase(), description);
    }

    /**
     * Returns a list of registered levels as a string.
     *
     * @return A string containing the list of registered levels and descriptions.
     */
    public String levelList() {
        return levelDescriptions.entrySet()
                .stream()
                .map(entry -> String.format("%s - %s", entry.getKey(), entry.getValue()))
                .collect(Collectors.joining("\n"));
    }

    /**
     * Returns the supplier method for the given level identifier.
     *
     * @param identifier The level identifier.
     * @return The supplier function for the level.
     */
    public Supplier<Level> getLevelSupplier(String identifier) {
        return levelSuppliers.get(identifier.toLowerCase());
    }
}
