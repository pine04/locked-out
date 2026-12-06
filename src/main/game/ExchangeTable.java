package game;

import java.util.ArrayList;
import java.util.List;

/**
 * An exchange table determines what trades can be made with a character and what items can be used on a fixture.
 * It consists of one or more entries, each defining a list of required input items. When these items are satisfied, the
 * entry can reward the player with some items or run some side effects.
 *
 * @author Quang Tung Ta
 */
public class ExchangeTable {
    /**
     * A list that temporarily stores items given by the player during an exchange.
     */
    private final List<Item> tmpInventory;
    /**
     * The list of exchange table entries.
     */
    private final List<ExchangeTableEntry> entries;

    /**
     * Constructs a new exchange table from the given builder.
     *
     * @param builder The Builder object to build from.
     */
    private ExchangeTable(Builder builder) {
        tmpInventory = new ArrayList<>();
        entries = builder.entries;
    }

    /**
     * Returns a boolean value indicating whether an item is accepted by the exchange table.
     * <p>
     * An item is considered accepted if there is an entry still accepting new exchanges and requiring that item.
     *
     * @param item The item to check.
     * @return A boolean value indicating whether the item is accepted.
     */
    private boolean accepts(Item item) {
        for (ExchangeTableEntry entry : entries) {
            if (entry.acceptsNewExchanges() && entry.requires(item.identifier())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Performs an exchange with the provided items, going over all entries.
     * <p>
     * This method first filters out items that are not accepted by the table and saves the accepted ones into a
     * temporary inventory. Then, for each entry, it performs an exchange with the temporary inventory. The results are
     * merged into one final exchange result.
     *
     * @param items The input items to the exchange.
     * @return The result of the exchange.
     */
    public ExchangeResult exchange(List<Item> items) {
        List<Item> rejectedItems = new ArrayList<>();
        for (Item item : items) {
            if (accepts(item)) {
                tmpInventory.add(item);
            } else {
                rejectedItems.add(item);
            }
        }

        ExchangeResult finalResult = ExchangeResult.empty();
        finalResult.addRejectedItems(rejectedItems);

        if (!tmpInventory.isEmpty()) {
            for (ExchangeTableEntry entry : entries) {
                ExchangeResult result = entry.tryExchange(tmpInventory);
                finalResult.merge(result);
                tmpInventory.removeAll(result.getConsumedItems());
                tmpInventory.removeAll(result.getReturnedItems());
            }
            List<Item> withheldItems = new ArrayList<>(tmpInventory);
            withheldItems.retainAll(items);
            finalResult.addWithheldItems(withheldItems);
        }

        return finalResult;
    }

    /**
     * A builder class to make the construction of an exchange table more elegant.
     */
    public static class Builder {
        /**
         * Mirrors <code>ExchangeTable.entries</code>.
         */
        private final List<ExchangeTableEntry> entries;

        /**
         * Creates a new builder object.
         */
        public Builder() {
            entries = new ArrayList<>();
        }

        /**
         * Adds an entry to the exchange table builder.
         *
         * @param entry The exchange table entry to add.
         * @return This builder object, useful for chaining operations.
         */
        public Builder addEntry(ExchangeTableEntry entry) {
            entries.add(entry);
            return this;
        }

        /**
         * Builds a new <code>ExchangeTable</code> object from the builder.
         *
         * @return A new <code>ExchangeTable</code> object.
         */
        public ExchangeTable build() {
            return new ExchangeTable(this);
        }
    }
}
