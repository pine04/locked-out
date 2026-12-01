package game;

/**
 * An enum that expresses whether an item is consumed or returned to the player after an exchange. For example, if 'ring'
 * is consumed, it should be gone from the player's inventory after performing the exchange. Otherwise, it should
 * be kept in their inventory.
 *
 * @author Quang Tung Ta
 */
public enum ItemConsumption {
    CONSUMED, RETURNED
}
