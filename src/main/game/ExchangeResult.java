package game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

/**
 * A class representing the result of an exchange (i.e. trade with a character or use items on a fixture), consisting
 * of rejected, consumed, returned, rewarded, and withheld items.
 *
 * @author Quang Tung Ta
 */
public class ExchangeResult {
    /**
     * A list of items rejected in the exchange.
     */
    private List<Item> rejectedItems;
    /**
     * A list of items consumed by the exchange.
     */
    private List<Item> consumedItems;
    /**
     * A list of items returned by the exchange.
     */
    private List<Item> returnedItems;
    /**
     * A list of items rewarded by the exchange.
     */
    private List<Item> rewardedItems;
    /**
     * A list of items withheld in the exchange.
     */
    private List<Item> withheldItems;

    /**
     * Constructs a new object from the specified Builder object.
     *
     * @param builder The Builder to construct the object from.
     */
    private ExchangeResult(Builder builder) {
        rejectedItems = builder.rejectedItems;
        consumedItems = builder.consumedItems;
        returnedItems = builder.returnedItems;
        rewardedItems = builder.rewardedItems;
        withheldItems = builder.withheldItems;
    }

    /**
     * Returns a new exchange result object with no items.
     *
     * @return A new empty exchange result.
     */
    public static ExchangeResult empty() {
        return new ExchangeResult.Builder().build();
    }

    /**
     * Merges the provided exchange result with this exchange result, concatenating their item lists.
     *
     * @param result The exchange result to be merged with this one.
     */
    public void merge(ExchangeResult result) {
        rejectedItems = Stream.concat(rejectedItems.stream(), result.rejectedItems.stream()).toList();
        consumedItems = Stream.concat(consumedItems.stream(), result.consumedItems.stream()).toList();
        returnedItems = Stream.concat(returnedItems.stream(), result.returnedItems.stream()).toList();
        rewardedItems = Stream.concat(rewardedItems.stream(), result.rewardedItems.stream()).toList();
        withheldItems = Stream.concat(withheldItems.stream(), result.withheldItems.stream()).toList();
    }

    /**
     * Returns an immutable list of rejected items from the exchange result.
     * <p>
     * Rejected items are items not accepted during the exchange. For example, if character Alex is only interested in
     * apples and the player gives them bananas, bananas are rejected and added into this list.
     *
     * @return An immutable list of rejected items.
     */
    public List<Item> getRejectedItems() {
        return Collections.unmodifiableList(rejectedItems);
    }

    /**
     * Returns an immutable list of consumed items from the exchange result.
     * <p>
     * Consumed items are items consumed during the exchange. For example, if the player uses eggs on the stove fixture
     * to make an omelet, the eggs are consumed and added into this list.
     *
     * @return An immutable list of consumed items.
     */
    public List<Item> getConsumedItems() {
        return Collections.unmodifiableList(consumedItems);
    }

    /**
     * Returns an immutable list of returned items from the exchange result.
     * <p>
     * Returned items are items not consumed during the exchange. For example, if the player uses scissors on the rope
     * fixture to obtain some string, they should still be able to keep the scissors.
     *
     * @return An immutable list of returned items.
     */
    public List<Item> getReturnedItems() {
        return Collections.unmodifiableList(returnedItems);
    }

    /**
     * Returns an immutable list of rewarded items from the exchange result.
     * <p>
     * Rewarded items are items rewarded to the player in the exchange. For example, if the player gives the character
     * Alex some apples to obtain oranges, the oranges are rewarded items.
     *
     * @return An immutable list of rewarded items.
     */
    public List<Item> getRewardedItems() {
        return Collections.unmodifiableList(rewardedItems);
    }

    /**
     * Returns an immutable list of withheld items from the exchange result.
     * <p>
     * Withheld items are items that are kept temporarily by a character or fixture due to an incomplete exchange. For
     * example, if the character Alex expects both apples and grapes but the player only gives them apples, the apples
     * are considered withheld items until the grapes are given.
     *
     * @return An immutable list of withheld items.
     */
    public List<Item> getWithheldItems() {
        return Collections.unmodifiableList(withheldItems);
    }

    /**
     * Adds one or more rejected items to the exchange result.
     *
     * @param rejectedItems The items to add.
     */
    public void addRejectedItems(List<Item> rejectedItems) {
        this.rejectedItems = Stream.concat(this.rejectedItems.stream(), rejectedItems.stream()).toList();
    }

    /**
     * Adds one or more withheld items to the exchange result.
     *
     * @param withheldItems The items to add.
     */
    public void addWithheldItems(List<Item> withheldItems) {
        this.withheldItems = Stream.concat(this.withheldItems.stream(), withheldItems.stream()).toList();
    }

    /**
     * A builder class to help make the construction of a new exchange result more elegant.
     */
    public static class Builder {
        /**
         * Mirrors <code>ExchangeResult.rejectedItems</code>.
         */
        private List<Item> rejectedItems;
        /**
         * Mirrors <code>ExchangeResult.consumedItems</code>.
         */
        private List<Item> consumedItems;
        /**
         * Mirrors <code>ExchangeResult.returnedItems</code>.
         */
        private List<Item> returnedItems;
        /**
         * Mirrors <code>ExchangeResult.rewardedItems</code>.
         */
        private List<Item> rewardedItems;
        /**
         * Mirrors <code>ExchangeResult.withheldItems</code>.
         */
        private List<Item> withheldItems;

        /**
         * Constructs a new builder object.
         */
        public Builder() {
            rejectedItems = new ArrayList<>();
            consumedItems = new ArrayList<>();
            returnedItems = new ArrayList<>();
            rewardedItems = new ArrayList<>();
            withheldItems = new ArrayList<>();
        }

        /**
         * Populates the list of rejected items.
         *
         * @param rejectedItems The rejected items.
         * @return This builder object, useful for chaining operations.
         */
        public Builder rejectedItems(List<Item> rejectedItems) {
            this.rejectedItems = rejectedItems;
            return this;
        }

        /**
         * Populates the list of consumed items.
         *
         * @param consumedItems The consumed items.
         * @return This builder object, useful for chaining operations.
         */
        public Builder consumedItems(List<Item> consumedItems) {
            this.consumedItems = consumedItems;
            return this;
        }

        /**
         * Populates the list of returned items.
         *
         * @param returnedItems The returned items.
         * @return This builder object, useful for chaining operations.
         */
        public Builder returnedItems(List<Item> returnedItems) {
            this.returnedItems = returnedItems;
            return this;
        }

        /**
         * Populates the list of rewarded items.
         *
         * @param rewardedItems The rewarded items.
         * @return This builder object, useful for chaining operations.
         */
        public Builder rewardedItems(List<Item> rewardedItems) {
            this.rewardedItems = rewardedItems;
            return this;
        }

        /**
         * Populates the list of withheld items.
         *
         * @param withheldItems The withheld items.
         * @return This builder object, useful for chaining operations.
         */
        public Builder withheldItems(List<Item> withheldItems) {
            this.withheldItems = withheldItems;
            return this;
        }

        /**
         * Builds a new exchange result object from this builder.
         *
         * @return A new exchange result object.
         */
        public ExchangeResult build() {
            return new ExchangeResult(this);
        }
    }
}
