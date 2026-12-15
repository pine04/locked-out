package game;

import org.junit.Before;
import org.junit.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;

public class InventoryTest {
    private Inventory inventory;

    @Before
    public void setUp() throws Exception {
        inventory = new Inventory(3);
    }

    @Test
    public void givenEmptyInventory_whenCallListItemsAsString_shouldReturnMessageSayingEmpty() {
        String result = inventory.listItemsAsString();

        assertEquals("Your inventory is empty.", result);
    }

    @Test
    public void givenNonemptyInventory_whenCallListItemsAsString_shouldReturnStringContainingItems() {
        inventory.add(new Item("Pizza", "Pizza"));
        inventory.add(new Item("Apple", "Apple"));
        String result = inventory.listItemsAsString();

        assertEquals("""
                             Inventory (2/3):
                             1. Pizza
                             2. Apple""", result);
    }

    @Test
    public void givenExistingItemId_whenCallGet_shouldReturnNonemptyOptionalWithItem() {
        Item item = new Item("Pizza", "Pizza");
        inventory.add(item);
        Optional<Item> itemOpt = inventory.get("Pizza");

        assertTrue(itemOpt.isPresent());
        assertEquals(item, itemOpt.get());
    }

    @Test
    public void givenExistingItemIdWithDifferentCapitalization_whenCallGet_shouldReturnNonemptyOptionalWithItem() {
        Item item = new Item("Pizza", "Pizza");
        inventory.add(item);
        Optional<Item> itemOpt = inventory.get("piZZa");

        assertTrue(itemOpt.isPresent());
        assertEquals(item, itemOpt.get());
    }

    @Test
    public void givenNonexistentItemId_whenCallGet_shouldReturnEmptyOptional() {
        Item item = new Item("Pizza", "Pizza");
        inventory.add(item);
        Optional<Item> itemOpt = inventory.get("apple");

        assertTrue(itemOpt.isEmpty());
    }

    @Test
    public void givenExistingItemIds_whenCallGetMany_shouldReturnListWithItems() {
        Item pizza =  new Item("Pizza", "Pizza");
        Item apple =  new Item("Apple", "Apple");
        inventory.add(pizza);
        inventory.add(apple);
        List<Item> items = inventory.getMany(List.of("Pizza", "Apple"));

        assertEquals(2, items.size());
        assertEquals(List.of(pizza, apple), items);
    }

    @Test
    public void givenExistingItemIdsWithDifferentCapitalization_whenCallGetMany_shouldReturnListWithItems() {
        Item pizza =  new Item("Pizza", "Pizza");
        Item apple =  new Item("Apple", "Apple");
        inventory.add(pizza);
        inventory.add(apple);
        List<Item> items = inventory.getMany(List.of("pizZa", "apPLE"));

        assertEquals(2, items.size());
        assertEquals(List.of(pizza, apple), items);
    }

    @Test
    public void givenNonexistentItemIds_whenCallGetMany_shouldReturnEmptyList() {
        Item pizza =  new Item("Pizza", "Pizza");
        Item apple =  new Item("Apple", "Apple");
        inventory.add(pizza);
        inventory.add(apple);
        List<Item> items = inventory.getMany(List.of("orange", "banana"));

        assertEquals(0, items.size());
    }

    @Test
    public void givenSomeNonexistentIds_whenCallGetMany_shouldStillReturnListWithSomeItems() {
        Item pizza =  new Item("Pizza", "Pizza");
        Item apple =  new Item("Apple", "Apple");
        inventory.add(pizza);
        inventory.add(apple);
        List<Item> items = inventory.getMany(List.of("Pizza", "Orange"));

        assertEquals(1, items.size());
        assertEquals(List.of(pizza), items);
    }

    @Test
    public void givenEnoughCapacity_whenCallAdd_shouldReturnTrue() {
        Item pizza =  new Item("Pizza", "Pizza");
        boolean result = inventory.add(pizza);
        Optional<Item> itemOpt = inventory.get("Pizza");

        assertTrue(result);
        assertTrue(itemOpt.isPresent());
        assertEquals(itemOpt.get(), pizza);
    }

    @Test
    public void givenFullCapacity_whenCallAdd_shouldReturnFalse() {
        Item pizza = new Item("Pizza", "Pizza");
        Item apple =  new Item("Apple", "Apple");
        Item orange = new Item("Orange", "Orange");
        Item bread = new Item("Bread", "Bread");
        inventory.add(apple);
        inventory.add(orange);
        inventory.add(bread);
        boolean result = inventory.add(pizza);
        Optional<Item> itemOpt = inventory.get("Pizza");

        assertFalse(result);
        assertTrue(itemOpt.isEmpty());
    }

    @Test
    public void givenExistingItemId_whenCallRemove_shouldReturnTrue() {
        Item item = new Item("Pizza", "Pizza");
        inventory.add(item);
        boolean result = inventory.remove("Pizza");
        Optional<Item> itemOpt = inventory.get("Pizza");

        assertTrue(result);
        assertTrue(itemOpt.isEmpty());
    }

    @Test
    public void givenExistingItemIdWithDifferentCapitalization_Remove_shouldReturnTrue() {
        Item item = new Item("Pizza", "Pizza");
        inventory.add(item);
        boolean result = inventory.remove("PiZzA");
        Optional<Item> itemOpt = inventory.get("Pizza");

        assertTrue(result);
        assertTrue(itemOpt.isEmpty());
    }

    @Test
    public void givenNonexistentItemId_whenCallRemove_shouldReturnFalse() {
        Item item = new Item("Pizza", "Pizza");
        inventory.add(item);
        boolean result = inventory.remove("orange");

        assertFalse(result);
    }
}