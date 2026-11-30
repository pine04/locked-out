package game;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

public class Inventory {
    private final int size;
    private final List<Item> items;

    public Inventory(int size) {
        this.size = size;
        this.items=new ArrayList<>(size);
    }

    public String listItemsAsString() {
        if (items.isEmpty()) return "Your inventory is empty.";
        StringBuilder sb = new StringBuilder("Inventory:\n");
        for (Item item : items) {
            sb.append("- ").append(item.identifier()).append("\n");
        }
        return sb.toString();
    }

    public Optional<Item> get(String identifier) {
        return items.stream().filter(item -> item.identifier().equalsIgnoreCase(identifier)).findFirst();
    }

    public List<Item> getMany(List<String> identifiers) {
        // todo: fix when refactor identifier system!
        return identifiers.stream().map(this::get).filter(Optional::isPresent).map(Optional::get).toList();
    }

    public boolean add(Item item) {
        if (items.size() >= size) {
            return false;
        }
        items.add(item);
        return true;
    }

    public boolean remove(String identifier) {
        return items.removeIf(item -> item.identifier().equalsIgnoreCase(identifier));
    }
}