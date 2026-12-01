package game;

import java.util.*;
import java.util.function.Supplier;

/**
 * An <code>ExchangeTableEntry</code> belongs to an <code>ExchangeTable</code> and represents a possible exchange (i.e.
 * a trade with a character or an interaction with a fixture) that the player can perform. It includes a list of required
 * items, a function that produces rewards, a function that runs some side effect when the exchange is successful, and
 * the maximum number of times that the exchange can be performed.
 *
 * @author Quang Tung Ta
 */
public class ExchangeTableEntry {
    /**
     * A map whose keys are the identifiers of the required input items (as strings) and whose values are the consumption
     * mode of the item (i.e. whether the item is consumed or returned to the player after the exchange).
     */
    private final Map<String, ItemConsumption> inputItems;
    /**
     * A supplier function that produces a list of items as reward.
     */
    private final Supplier<List<Item>> reward;
    /**
     * A function that performs some side effect when the exchange is successful.
     */
    private final SideEffect sideEffect;
    /**
     * The max number of times that the exchange can be performed. Negative values mean that there is no limit.
     */
    private final int maxTimesRewarded;
    /**
     * The number of times that the exchange has been performed.
     */
    private int timesRewarded;

    /**
     * Constructs a new object from the provided builder.
     *
     * @param builder The Builder object to build from.
     */
    private ExchangeTableEntry(Builder builder) {
        inputItems = builder.inputItems;
        reward = builder.reward;
        sideEffect = builder.sideEffect;
        timesRewarded = 0;
        maxTimesRewarded = builder.maxTimesRewarded;
    }

    /**
     * Returns a boolean value indicating whether this entry still accepts new exchanges.
     *
     * @return A boolean value.
     */
    public boolean acceptsNewExchanges() {
        return maxTimesRewarded < 0 || timesRewarded < maxTimesRewarded;
    }

    /**
     * Performs the exchange against the provided list of items.
     * <p>
     * The exchange will fail if the reward limit has been reached or if one of the required items is missing from the
     * list. Once the exchange is successful, the reward and side effect functions will be invoked.
     *
     * @param items The input items to the exchange.
     * @return The result of the exchange.
     */
    public ExchangeResult tryExchange(List<Item> items) {
        if (!acceptsNewExchanges()) {
            return ExchangeResult.empty();
        }

        List<Item> consumedItems = new ArrayList<>();
        List<Item> returnedItems = new ArrayList<>();
        for (String requiredItemId : inputItems.keySet()) {
            Optional<Item> item =
                    items.stream().filter(i -> i.identifier().equalsIgnoreCase(requiredItemId)).findFirst();
            if (item.isEmpty()) {
                return ExchangeResult.empty();
            }
            if (inputItems.get(requiredItemId) == ItemConsumption.CONSUMED) {
                consumedItems.add(item.get());
            } else if (inputItems.get(requiredItemId) == ItemConsumption.RETURNED) {
                returnedItems.add(item.get());
            }
        }

        List<Item> rewardedItems;
        if (reward != null) {
            rewardedItems = reward.get();
        } else {
            rewardedItems = new ArrayList<>();
        }

        if (sideEffect != null) {
            sideEffect.execute();
        }

        timesRewarded++;

        return new ExchangeResult.Builder().consumedItems(consumedItems)
                .returnedItems(returnedItems)
                .rewardedItems(rewardedItems)
                .build();
    }

    /**
     * Returns a boolean value indicating whether the provided item identifier is required in the exchange.
     *
     * @param itemIdentifier The item identifier.
     * @return A boolean value indicating whether the item identifier is required.
     */
    public boolean requires(String itemIdentifier) {
        return inputItems.keySet().stream().anyMatch(itemIdentifier::equalsIgnoreCase);
    }

    /**
     * A builder class to make the construction of a new <code>ExchangeTableEntry</code> more elegant.
     */
    public static class Builder {
        /**
         * Mirrors <code>ExchangeTableEntry.inputItems</code>.
         */
        private final Map<String, ItemConsumption> inputItems;
        /**
         * Mirrors <code>ExchangeTableEntry.reward</code>.
         */
        private Supplier<List<Item>> reward;
        /**
         * Mirrors <code>ExchangeTableEntry.sideEffect</code>.
         */
        private SideEffect sideEffect;
        /**
         * Mirrors <code>ExchangeTableEntry.maxTimesRewarded</code>.
         */
        private int maxTimesRewarded;

        /**
         * Constructs a new builder object.
         */
        public Builder() {
            inputItems = new HashMap<>();
            maxTimesRewarded = -1;
        }

        /**
         * Adds a new item identifier to the map of required items along with its consumption mode.
         *
         * @param itemIdentifier The item identifier.
         * @param consumption    The item's consumption mode.
         * @return This builder object, useful for chaining operations.
         */
        public Builder addItem(String itemIdentifier, ItemConsumption consumption) {
            inputItems.put(itemIdentifier, consumption);
            return this;
        }

        /**
         * Sets the reward function of the entry.
         *
         * @param reward The reward function.
         * @return This builder object, useful for chaining operations.
         */
        public Builder reward(Supplier<List<Item>> reward) {
            this.reward = reward;
            return this;
        }

        /**
         * Sets the side effect function of the entry.
         *
         * @param sideEffect The side effect function.
         * @return This builder object, useful for chaining operations.
         */
        public Builder sideEffect(SideEffect sideEffect) {
            this.sideEffect = sideEffect;
            return this;
        }

        /**
         * Sets the maximum number of successful exchanges.
         *
         * @param maxTimesRewarded The maximum number of exchanges.
         * @return This builder object, useful for chaining operations.
         */
        public Builder maxTimesRewarded(int maxTimesRewarded) {
            this.maxTimesRewarded = maxTimesRewarded;
            return this;
        }

        /**
         * Builds a new <code>ExchangeTableEntry</code> object from this builder object.
         *
         * @return A new <code>ExchangeTableEntry</code> object.
         */
        public ExchangeTableEntry build() {
            return new ExchangeTableEntry(this);
        }
    }
}
