package command;

import game.Game;

import java.util.regex.Matcher;

/**
 * A class representing the drop operation, which lets the player drop an item from their inventory.
 *
 * @author Quang Tung Ta
 */
public class DropCommand extends Command {
    private String itemIdentifier;

    public DropCommand(Game game) {
        super(game);
    }

    @Override
    public String getSyntax() {
        return CommandConstants.DROP_COMMAND_SYNTAX;
    }

    @Override
    public String getDescription() {
        return CommandConstants.DROP_COMMAND_DESCRIPTION;
    }

    /**
     * {@inheritDoc}
     * <p>
     * This operation saves the item identifier argument provided by the user into the command's internal state.
     */
    @Override
    protected CommandParseStatus handleParse(String userInput) {
        Matcher matcher = CommandConstants.DROP_COMMAND_PATTERN.matcher(userInput);

        if (matcher.matches()) {
            itemIdentifier = matcher.group(1);
            return CommandParseStatus.SUCCESS;
        } else if (userInput.startsWith(CommandConstants.DROP_COMMAND_START)) {
            return CommandParseStatus.WRONG_SYNTAX;
        } else {
            return CommandParseStatus.NOT_RECOGNIZED;
        }
    }

    @Override
    public String execute() {
        return game.getCurrentLevel().getPlayer().drop(itemIdentifier);
    }
}
