package command;

import game.Game;

import java.util.regex.Matcher;

/**
 * A class representing the move operation, which lets the player move from one location to another.
 *
 * @author Quang Tung Ta
 */
public class MoveCommand extends Command {
    private String locationIdentifier;

    public MoveCommand(Game game) {
        super(game);
    }

    @Override
    public String getSyntax() {
        return CommandConstants.MOVE_COMMAND_SYNTAX;
    }

    @Override
    public String getDescription() {
        return CommandConstants.MOVE_COMMAND_DESCRIPTION;
    }

    /**
     * {@inheritDoc}
     * <p>
     * This operation saves the location identifier argument provided by the user into the command's internal state.
     */
    @Override
    protected CommandParseStatus handleParse(String userInput) {
        Matcher matcher = CommandConstants.MOVE_COMMAND_PATTERN.matcher(userInput);

        if (matcher.matches()) {
            locationIdentifier = matcher.group(1);
            return CommandParseStatus.SUCCESS;
        } else if (userInput.startsWith(CommandConstants.MOVE_COMMAND_START)) {
            return CommandParseStatus.WRONG_SYNTAX;
        } else {
            return CommandParseStatus.NOT_RECOGNIZED;
        }
    }

    @Override
    public String execute() {
        return game.getCurrentLevel().getPlayer().moveTo(locationIdentifier);
    }
}
