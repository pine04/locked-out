package command;

import game.Game;

import java.util.regex.Matcher;

/**
 * A class representing the unlock operation, which lets the player unlock the exit to a location with a key.
 *
 * @author Quang Tung Ta
 */
public class UnlockCommand extends Command {
    private String locationIdentifier;
    private String keyItemIdentifier;

    public UnlockCommand(Game game) {
        super(game);
    }

    @Override
    public String getSyntax() {
        return CommandConstants.UNLOCK_COMMAND_SYNTAX;
    }

    @Override
    public String getDescription() {
        return CommandConstants.UNLOCK_COMMAND_DESCRIPTION;
    }

    /**
     * {@inheritDoc}
     * <p>
     * This operation saves the location identifier and key identifier arguments provided by the user into the command's
     * internal state.
     */
    @Override
    protected CommandParseStatus handleParse(String userInput) {
        Matcher matcher = CommandConstants.UNLOCK_COMMAND_PATTERN.matcher(userInput);

        if (matcher.matches()) {
            locationIdentifier = matcher.group(1);
            keyItemIdentifier = matcher.group(2);
            return CommandParseStatus.SUCCESS;
        } else if (userInput.startsWith(CommandConstants.UNLOCK_COMMAND_START)) {
            return CommandParseStatus.WRONG_SYNTAX;
        } else {
            return CommandParseStatus.NOT_RECOGNIZED;
        }
    }

    @Override
    public String execute() {
        return game.getCurrentLevel().getPlayer().unlockExitTo(locationIdentifier, keyItemIdentifier);
    }
}
