package game;

/**
 * A record representing an item in the game. Items can be picked up, dropped, traded with characters, and used on
 * fixtures.
 *
 * @param identifier  The item's identifier.
 * @param description The item's description.
 *
 * @author Quang Tung Ta
 */
public record Item(String identifier, String description) {}
