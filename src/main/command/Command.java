package command;

import game.Game;

/**
 * An abstract class representing a command that the user can enter to perform some operation in the game.
 *
 * @author Quang Tung Ta
 */
public abstract class Command {
    /**
     * A reference to the currently running game.
     */
    protected final Game game;

    /**
     * Creates a new command with a reference to the running game.
     *
     * @param game The running game object.
     */
    public Command(Game game) {
        this.game = game;
    }

    /**
     * Returns the correct syntax of the command.
     *
     * @return A string describing the command's syntax.
     */
    public abstract String getSyntax();

    /**
     * Returns the command's description.
     *
     * @return A string containing the command's description.
     */
    public abstract String getDescription();

    /**
     * Preprocesses and parses the input entered by the user.
     *
     * @param userInput The raw input entered by the user.
     * @return The status of parsing the input.
     */
    public final CommandParseStatus parse(String userInput) {
        String cleanInput = preProcess(userInput);
        return handleParse(cleanInput);
    }

    /**
     * Executes the command.
     *
     * @return A string containing the result of the execution.
     */
    public abstract String execute();

    /**
     * Preprocesses the raw input entered by the user. This method removes all leading and trailing whitespaces from the
     * input, lowercases it, and replaces all blocks of consecutive whitespaces with single whitespaces.
     * <p>
     * Example: <code>preProcess("  AbCdE   ghI   ") -> "abcde ghi"</code>
     *
     * @param userInput The raw input entered by the user.
     * @return The preprocessed input.
     */
    private String preProcess(String userInput) {
        return userInput.trim().toLowerCase().replaceAll("\\s+", " ");
    }

    /**
     * Parses the input entered by the user.
     *
     * @param userInput The user input.
     * @return The status of parsing the input.
     */
    protected abstract CommandParseStatus handleParse(String userInput);
}
