package game;

import utils.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * A class representing the player, which has an inventory and a location. A new player object should be created
 * each time a level is started.
 *
 * @author Quang Tung Ta, Abdullah Sajid
 */
public class Player {
    /**
     * The player's inventory.
     */
    private final Inventory inventory;
    /**
     * The player's location.
     */
    private Location location;

    /**
     * Constructs a new player object with the given starting location and inventory.
     *
     * @param startLocation The starting location.
     * @param inventory     The player's inventory.
     */
    public Player(Location startLocation, Inventory inventory) {
        this.inventory = inventory;
        location = startLocation;
    }

    /**
     * Returns a string description of the player's current location.
     *
     * @return The description of the player's location as a string.
     */
    public String look() {
        if (location == null) {
            return "You are nowhere.";
        }
        return location.describe();
    }

    /**
     * Picks up an item at the player's location, adding it to the player's inventory.
     *
     * @param identifier The identifier of the item to pick up.
     * @return A string describing the outcome of the pickup operation.
     */
    public String pickUp(String identifier) {
        Optional<Item> itemOpt = location.getItem(identifier);
        if (itemOpt.isEmpty()) {
            return "There is no '" + identifier + "' here.";
        }
        Item item = itemOpt.get();
        if (inventory.add(item)) {
            location.removeItem(item);
            return "You picked up the " + item.identifier() + ".";
        } else {
            return "Your inventory is full! Consider dropping some items with 'drop <item>'.";
        }
    }

    /**
     * Drops an item to the player's location, removing it from the player's inventory and adding it to the location.
     *
     * @param identifier The identifier of the item to drop.
     * @return A string describing the outcome of the drop operation.
     */
    public String drop(String identifier) {
        Optional<Item> itemOpt = inventory.get(identifier);
        if (itemOpt.isEmpty()) {
            return "You don't have a '" + identifier + "' in your inventory.";
        }
        Item item = itemOpt.get();
        inventory.remove(identifier);
        location.addItem(item);
        return "You dropped the " + item.identifier() + ".";
    }

    /**
     * Returns a string describing the contents of the player's inventory.
     *
     * @return The description of the player's inventory as a string.
     */
    public String showInventory() {
        return inventory.listItemsAsString();
    }

    /**
     * Talks to a character at the player's location.
     *
     * @param characterIdentifier The identifier of the character to talk to.
     * @return A string describing the outcome of the talk operation, which is the character's dialogue if they exist.
     */
    public String talkTo(String characterIdentifier) {
        Optional<Character> charOpt = location.getCharacter(characterIdentifier);
        if (charOpt.isEmpty()) {
            return "There is no " + characterIdentifier + " here.";
        }
        return charOpt.get().talk();
    }

    /**
     * Gives one or more items to a character at the player's location.
     *
     * @param characterIdentifier The identifier of the character to give to.
     * @param itemIdentifiers     The identifiers of the items to give.
     * @return A string describing the outcome of the give operation.
     */
    public String give(String characterIdentifier, List<String> itemIdentifiers) {
        Optional<Character> characterOpt = location.getCharacter(characterIdentifier);
        if (characterOpt.isEmpty()) {
            return String.format("There is no character named %s in this location.", characterIdentifier);
        }

        List<Item> items = inventory.getMany(itemIdentifiers);
        if (items.size() < itemIdentifiers.size()) {
            return buildMissingItemsMessage(itemIdentifiers, items);
        }

        Character character = characterOpt.get();
        ExchangeResult giveResult = character.trade(items);
        List<Item> abandonedItems = handleExchangeResult(giveResult);

        return buildGiveMessage(character, giveResult, abandonedItems);
    }

    /**
     * Uses one or more items on a fixture at the player's location.
     *
     * @param fixtureIdentifier The identifier of the fixture to interact with.
     * @param itemIdentifiers   The identifiers of the items to use.
     * @return A string describing the outcome of the use operation.
     */
    public String useOn(String fixtureIdentifier, List<String> itemIdentifiers) {
        Optional<Fixture> fixtureOpt = location.getFixture(fixtureIdentifier);
        if (fixtureOpt.isEmpty()) {
            return String.format("There is no %s in this location.", fixtureIdentifier);
        }

        List<Item> items = inventory.getMany(itemIdentifiers);
        if (items.size() < itemIdentifiers.size()) {
            return buildMissingItemsMessage(itemIdentifiers, items);
        }

        Fixture fixture = fixtureOpt.get();
        ExchangeResult giveResult = fixture.interact(items);
        List<Item> abandonedItems = handleExchangeResult(giveResult);

        return buildUseOnMessage(fixture, giveResult, abandonedItems);
    }

    /**
     * Moves the player to a destination connected to the player's current location.
     *
     * @param locationIdentifier The identifier of the destination location.
     * @return A string describing the outcome of the move operation.
     */
    public String moveTo(String locationIdentifier) {
        GetDestinationResult destinationResult = location.getDestination(locationIdentifier);
        switch (destinationResult.status()) {
            case SUCCESS:
                location = destinationResult.location().orElse(location);
                return String.format("Moved to %s.", locationIdentifier);
            case EXIT_LOCKED:
                return String.format("The exit to %s is currently locked. You can open it with %s.", locationIdentifier,
                                     destinationResult.requiredKey());
            case NONEXISTENT_DESTINATION:
                return String.format("You can't go to %s from here.", locationIdentifier);
        }
        return "";
    }

    /**
     * Unlocks the exit to a destination location with a key.
     *
     * @param locationIdentifier The identifier of the destination location.
     * @param keyIdentifier      The identifier of the key to use.
     * @return A string describing the outcome of the unlock operation.
     */
    public String unlockExitTo(String locationIdentifier, String keyIdentifier) {
        Optional<Item> keyOpt = inventory.get(keyIdentifier);
        if (keyOpt.isEmpty()) {
            return String.format("You don't have %s in your inventory.", keyIdentifier);
        }
        UnlockExitStatus status = location.unlockExit(locationIdentifier, keyOpt.get());
        switch (status) {
            case SUCCESS:
                inventory.remove(keyIdentifier);
                return String.format("Unlocked %s with %s.", locationIdentifier, keyIdentifier);
            case ALREADY_UNLOCKED:
                return String.format("%s already unlocked.", StringUtils.capitalize(locationIdentifier));
            case INCORRECT_KEY:
                return String.format("You can't use this key to unlock %s.", locationIdentifier);
            case NONEXISTENT_DESTINATION:
                return String.format("You can't go to %s from here.", locationIdentifier);
        }
        return "";
    }

    /**
     * Handles the result of an exchange by adding/removing items to/from the player's inventory.
     * <p>
     * All consumed and withheld items in the exchange result are removed from the player's inventory.
     * <p>
     * Rewarded items are added to the player's inventory as long as it is not full. Once the inventory is full, excess
     * items are left at the location.
     *
     * @param exchangeResult The <code>ExchangeResult</code> to handle.
     * @return A list of <code>Item</code>s left behind at the player's location.
     */
    private List<Item> handleExchangeResult(ExchangeResult exchangeResult) {
        for (Item consumedItem : exchangeResult.getConsumedItems()) {
            inventory.remove(consumedItem.identifier());
        }

        for (Item withheldItem : exchangeResult.getWithheldItems()) {
            inventory.remove(withheldItem.identifier());
        }

        List<Item> abandonedItems = new ArrayList<>();
        for (Item rewardedItem : exchangeResult.getRewardedItems()) {
            boolean added = inventory.add(rewardedItem);
            if (!added) {
                location.addItem(rewardedItem);
                abandonedItems.add(rewardedItem);
            }
        }

        return abandonedItems;
    }

    /**
     * Builds a message listing the items that do not exist in the player's inventory.
     *
     * @param itemIdentifiers The identifiers that were searched for in the inventory.
     * @param actualItems     The list of items that actually exist in the inventory.
     * @return A string listing the missing items.
     */
    private String buildMissingItemsMessage(List<String> itemIdentifiers, List<Item> actualItems) {
        List<String> actualItemIds = actualItems.stream().map(Item::identifier).toList();
        List<String> nonExistentIds = itemIdentifiers.stream()
                .filter(id -> actualItemIds.stream().noneMatch(actualId -> actualId.equalsIgnoreCase(id)))
                .toList();
        return String.format("You don't have these items in your inventory: %s.",
                             StringUtils.joinWithAnd(nonExistentIds));
    }

    /**
     * Builds a message explaining the result of the give operation.
     *
     * @param character      The character that was given to.
     * @param exchangeResult The result of the give operation.
     * @param abandonedItems The list of rewards abandoned at the location because the player's inventory is full.
     * @return A string describing the give result.
     */
    private String buildGiveMessage(Character character, ExchangeResult exchangeResult, List<Item> abandonedItems) {
        List<String> messages = new ArrayList<>();
        if (!exchangeResult.getRejectedItems().isEmpty()) {
            List<String> itemNames = exchangeResult.getRejectedItems().stream().map(Item::identifier).toList();
            messages.add(String.format("%s doesn't seem interested in %s.", character.getName(),
                                       StringUtils.joinWithAnd(itemNames)));
        }
        if (!exchangeResult.getReturnedItems().isEmpty()) {
            List<String> itemNames = exchangeResult.getReturnedItems().stream().map(Item::identifier).toList();
            messages.add(String.format("%s feels thankful for your %s and has given them back.", character.getName(),
                                       StringUtils.joinWithAnd(itemNames)));
        }
        if (!exchangeResult.getRewardedItems().isEmpty()) {
            List<String> itemNames = exchangeResult.getRewardedItems().stream().map(Item::identifier).toList();
            messages.add(String.format("%s gives you %s in return.", character.getName(),
                                       StringUtils.joinWithAnd(itemNames)));
        }
        if (!abandonedItems.isEmpty()) {
            messages.add(buildAbandonedItemsMessage(abandonedItems));
        }
        if (!exchangeResult.getWithheldItems().isEmpty()) {
            List<String> itemNames = exchangeResult.getWithheldItems().stream().map(Item::identifier).toList();
            messages.add(
                    String.format("%s accepts your %s but needs something else to go with them.", character.getName(),
                                  StringUtils.joinWithAnd(itemNames)));
        }
        return String.join("\n\n", messages);
    }

    /**
     * Builds a message explaining the result of the use operation.
     *
     * @param fixture        The fixture that was interacted with.
     * @param exchangeResult The result of the use operation.
     * @param abandonedItems The list of rewards abandoned at the location because the player's inventory is full.
     * @return A string describing the use result.
     */
    private String buildUseOnMessage(Fixture fixture, ExchangeResult exchangeResult, List<Item> abandonedItems) {
        List<String> messages = new ArrayList<>();
        if (!exchangeResult.getRejectedItems().isEmpty()) {
            List<String> itemNames = exchangeResult.getRejectedItems().stream().map(Item::identifier).toList();
            messages.add(
                    String.format("You can't use %s on %s.", StringUtils.joinWithAnd(itemNames), fixture.getName()));
        }
        if (!exchangeResult.getReturnedItems().isEmpty()) {
            List<String> itemNames = exchangeResult.getReturnedItems().stream().map(Item::identifier).toList();
            messages.add(String.format("You can still keep your %s after using them on %s.",
                                       StringUtils.joinWithAnd(itemNames), fixture.getName()));
        }
        if (!exchangeResult.getRewardedItems().isEmpty()) {
            List<String> itemNames = exchangeResult.getRewardedItems().stream().map(Item::identifier).toList();
            messages.add(String.format("You receive %s from %s as a reward.", StringUtils.joinWithAnd(itemNames),
                                       fixture.getName()));
        }
        if (!abandonedItems.isEmpty()) {
            messages.add(buildAbandonedItemsMessage(abandonedItems));
        }
        if (!exchangeResult.getWithheldItems().isEmpty()) {
            List<String> itemNames = exchangeResult.getWithheldItems().stream().map(Item::identifier).toList();
            messages.add(String.format("You use %s on %s, but perhaps something else is also needed.",
                                       StringUtils.joinWithAnd(itemNames), fixture.getName()));
        }
        return String.join("\n\n", messages);
    }

    /**
     * Builds a message listing the items abandoned at the player's location because their inventory is full.
     *
     * @param items The abandoned items.
     * @return A string listing the abandoned items.
     */
    private String buildAbandonedItemsMessage(List<Item> items) {
        List<String> itemNames = items.stream().map(Item::identifier).toList();
        return String.format(
                "However, as your inventory is full, you had to leave %s at your location. You need to take some items off your inventory to pick them up.",
                StringUtils.joinWithAnd(itemNames));
    }
}
