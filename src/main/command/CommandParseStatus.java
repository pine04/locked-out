package command;

/**
 * An enum containing the different possible outcomes of parsing a command.
 *
 * @author Quang Tung Ta
 */
public enum CommandParseStatus {
    /**
     * The command entered by the user is recognized and syntactically correct.
     */
    SUCCESS,
    /**
     * The command entered by the user is not recognized.
     */
    NOT_RECOGNIZED,
    /**
     * The command entered by the user is a recognized command, but its syntax is incorrect.
     */
    WRONG_SYNTAX
}
