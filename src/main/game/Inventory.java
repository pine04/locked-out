package game;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * A class representing the player's inventory, which can store items up to a given capacity.
 *
 * @author Quang Tung Ta, Abdullah Sajid
 */
public class Inventory {
    /**
     * The inventory's capacity.
     */
    private final int capacity;
    /**
     * The list of items currently stored in the inventory.
     */
    private final List<Item> items;

    /**
     * Constructs a new inventory object with the given capacity.
     *
     * @param capacity The inventory's capacity.
     */
    public Inventory(int capacity) {
        this.capacity = capacity;
        this.items = new ArrayList<>(capacity);
    }

    /**
     * Returns a string listing the items in the inventory.
     *
     * @return A string listing the items.
     */
    public String listItemsAsString() {
        if (items.isEmpty()) {
            return "Your inventory is empty.";
        }
        StringBuilder sb = new StringBuilder("Inventory (%d/%d):".formatted(items.size(), capacity));
        for (int i = 0; i < items.size(); i++) {
            sb.append("\n").append(i + 1).append(". ").append(items.get(i).identifier());
        }
        return sb.toString();
    }

    /**
     * Returns an item from the inventory with the given identifier.
     *
     * @param identifier The item's identifier.
     * @return An <code>Optional</code> containing the item.
     */
    public Optional<Item> get(String identifier) {
        return items.stream().filter(item -> item.identifier().equalsIgnoreCase(identifier)).findFirst();
    }

    /**
     * Returns a list of items from the inventory with the given identifiers.
     *
     * @param identifiers The identifiers of the items to get.
     * @return A list of items with the given identifiers.
     */
    public List<Item> getMany(List<String> identifiers) {
        return identifiers.stream().map(this::get).filter(Optional::isPresent).map(Optional::get).toList();
    }

    /**
     * Adds an item to the inventory if it is not full.
     *
     * @param item The item to add.
     * @return A boolean value indicating whether the item has been successfully added.
     */
    public boolean add(Item item) {
        if (items.size() >= capacity) {
            return false;
        }
        items.add(item);
        return true;
    }

    /**
     * Removes the item with the given identifier from the inventory.
     *
     * @param identifier The identifier of the item to remove.
     * @return A boolean value indicating whether the item has been successfully removed.
     */
    public boolean remove(String identifier) {
        return items.removeIf(item -> item.identifier().equalsIgnoreCase(identifier));
    }
}