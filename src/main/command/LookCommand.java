package command;

import game.Game;

/**
 * A class representing the look operation, which lets the player see what is around them.
 *
 * @author Quang Tung Ta
 */
public class LookCommand extends Command {
    public LookCommand(Game game) {
        super(game);
    }

    @Override
    public String getSyntax() {
        return CommandConstants.LOOK_COMMAND_SYNTAX;
    }

    @Override
    public String getDescription() {
        return CommandConstants.LOOK_COMMAND_DESCRIPTION;
    }

    @Override
    protected CommandParseStatus handleParse(String userInput) {
        if (userInput.equals(CommandConstants.LOOK_COMMAND_SYNTAX)) {
            return CommandParseStatus.SUCCESS;
        } else if (userInput.startsWith(CommandConstants.LOOK_COMMAND_SYNTAX)) {
            return CommandParseStatus.WRONG_SYNTAX;
        } else {
            return CommandParseStatus.NOT_RECOGNIZED;
        }
    }

    @Override
    public String execute() {
        return game.getCurrentLevel().getPlayer().look();
    }
}
