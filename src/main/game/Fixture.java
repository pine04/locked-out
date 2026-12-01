package game;

import java.util.List;

/**
 * A class representing a fixture that the player can use items on.
 *
 * @author Quang Tung Ta
 */
public class Fixture {
    /**
     * The fixture's identifier.
     */
    private final String identifier;
    /**
     * The fixture's name.
     */
    private final String name;
    /**
     * The fixture's exchange table, which determines what items can be used on it.
     */
    private final ExchangeTable exchangeTable;

    /**
     * Constructs a new fixture with the provided identifier, name, and exchange table.
     *
     * @param identifier    The fixture's identifier.
     * @param name          The fixture's name.
     * @param exchangeTable The fixture's exchange table.
     */
    public Fixture(String identifier, String name, ExchangeTable exchangeTable) {
        this.identifier = identifier;
        this.name = name;
        this.exchangeTable = exchangeTable;
    }

    /**
     * Uses a list of items on the fixture.
     *
     * @param items The items to use on the fixture.
     * @return The result of the interaction.
     */
    public ExchangeResult interact(List<Item> items) {
        return exchangeTable.exchange(items);
    }

    /**
     * Returns the fixture's identifier.
     *
     * @return The fixture's identifier as a string.
     */
    public String getIdentifier() {
        return identifier;
    }

    /**
     * Returns the fixture's name.
     *
     * @return The fixture's name as a string.
     */
    public String getName() {
        return name;
    }
}
