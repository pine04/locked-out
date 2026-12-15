package command;

import game.Game;

/**
 * A class representing the quit operation, which lets the player exit the game.
 *
 * @author Quang Tung Ta
 */
public class QuitCommand extends Command {
    public QuitCommand(Game game) {
        super(game);
    }

    @Override
    public String getSyntax() {
        return CommandConstants.QUIT_COMMAND_SYNTAX;
    }

    @Override
    public String getDescription() {
        return CommandConstants.QUIT_COMMAND_DESCRIPTION;
    }

    @Override
    public CommandParseStatus handleParse(String userInput) {
        if (userInput.equals(CommandConstants.QUIT_COMMAND_SYNTAX)) {
            return CommandParseStatus.SUCCESS;
        } else if (userInput.startsWith(CommandConstants.QUIT_COMMAND_SYNTAX)) {
            return CommandParseStatus.WRONG_SYNTAX;
        } else {
            return CommandParseStatus.NOT_RECOGNIZED;
        }
    }

    @Override
    public String execute() {
        game.stop();
        return "Goodbye!";
    }
}
