package game;

import java.util.List;

/**
 * A class representing a non-playable character that the player can talk to and trade items with.
 *
 * @author Quang Tung Ta, Abdullah Sajid
 */
public class Character {
    /**
     * The character's identifier.
     */
    private final String identifier;
    /**
     * The character's name.
     */
    private final String name;
    /**
     * The character's dialogue when the player talks to them.
     */
    private final String dialogue;
    /**
     * The character's exchange table, which determines what trades the player can make with them.
     */
    private ExchangeTable exchangeTable;

    /**
     * Constructs a new character with the provided identifier, name, and dialogue.
     *
     * @param identifier The character's identifier.
     * @param name       The character's name.
     * @param dialogue   The character's dialogue.
     */
    public Character(String identifier, String name, String dialogue) {
        this.identifier = identifier;
        this.name = name;
        this.dialogue = dialogue;
    }

    /**
     * Constructs a new character with the provided identifier, name, dialogue, and exchange table.
     *
     * @param identifier    The character's identifier.
     * @param name          The character's name.
     * @param dialogue      The character's dialogue.
     * @param exchangeTable The character's exchange table.
     */
    public Character(String identifier, String name, String dialogue, ExchangeTable exchangeTable) {
        this.identifier = identifier;
        this.name = name;
        this.dialogue = dialogue;
        this.exchangeTable = exchangeTable;
    }

    /**
     * Returns the character's dialogue.
     *
     * @return A string containing the character's dialogue.
     */
    public String talk() {
        return dialogue;
    }

    /**
     * Trades a list of items with this character.
     *
     * @param items The items to give the characters.
     * @return The result of the trade.
     */
    public ExchangeResult trade(List<Item> items) {
        if (exchangeTable != null) {
            return exchangeTable.exchange(items);
        }
        return ExchangeResult.empty();
    }

    /**
     * Returns the character's identifier.
     *
     * @return The character's identifier as a string.
     */
    public String getIdentifier() {
        return identifier;
    }

    /**
     * Returns the character's name.
     *
     * @return The character's name as a string.
     */
    public String getName() {
        return name;
    }
}
