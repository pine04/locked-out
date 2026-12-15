package command;

import game.Game;

import java.util.regex.Matcher;

/**
 * A class representing the pickup operation, which lets the player pick up an item at their location and add it into
 * their inventory.
 *
 * @author Quang Tung Ta
 */
public class PickUpCommand extends Command {
    private String itemIdentifier;

    public PickUpCommand(Game game) {
        super(game);
    }

    @Override
    public String getSyntax() {
        return CommandConstants.PICK_UP_COMMAND_SYNTAX;
    }

    @Override
    public String getDescription() {
        return CommandConstants.PICK_UP_COMMAND_DESCRIPTION;
    }

    /**
     * {@inheritDoc}
     * <p>
     * This operation saves the item identifier argument provided by the user into the command's internal state.
     */
    @Override
    protected CommandParseStatus handleParse(String userInput) {
        Matcher matcher = CommandConstants.PICK_UP_COMMAND_PATTERN.matcher(userInput);

        if (matcher.matches()) {
            itemIdentifier = matcher.group(1).strip();
            return CommandParseStatus.SUCCESS;
        } else if (userInput.startsWith(CommandConstants.PICK_UP_COMMAND_START)) {
            return CommandParseStatus.WRONG_SYNTAX;
        } else {
            return CommandParseStatus.NOT_RECOGNIZED;
        }
    }

    @Override
    public String execute() {
        return game.getCurrentLevel().getPlayer().pickUp(itemIdentifier);
    }
}
