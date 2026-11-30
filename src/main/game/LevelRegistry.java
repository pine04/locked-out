package game;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class LevelRegistry {
    private final Map<String, Supplier<Level>> levelSuppliers;
    private final Map<String, String> levelDescriptions;

    public LevelRegistry() {
        levelSuppliers = new HashMap<>();
        levelDescriptions = new HashMap<>();
    }

    public void registerLevel(String identifier, Supplier<Level> levelSupplier, String description) {
        levelSuppliers.put(identifier, levelSupplier);
        levelDescriptions.put(identifier, description);
    }

    public String levelList() {
        return levelDescriptions.entrySet()
                .stream()
                .map(entry -> String.format("%s - %s", entry.getKey(), entry.getValue()))
                .collect(Collectors.joining("\n"));
    }

    public Supplier<Level> getLevelSupplier(String identifier) {
        return levelSuppliers.get(identifier);
    }
}
