package command;

import game.Game;

import java.util.List;
import java.util.regex.Matcher;

import static utils.StringUtils.splitAndDedupe;

/**
 * A class representing the use operation, which lets the player use one or more items on a fixture.
 *
 * @author Quang Tung Ta
 */
public class UseCommand extends Command {
    private List<String> itemIdentifiers;
    private String fixtureIdentifier;

    public UseCommand(Game game) {
        super(game);
    }

    @Override
    public String getSyntax() {
        return CommandConstants.USE_COMMAND_SYNTAX;
    }

    @Override
    public String getDescription() {
        return CommandConstants.USE_COMMAND_DESCRIPTION;
    }

    /**
     * {@inheritDoc}
     * <p>
     * This operation saves the item identifiers and fixture identifier arguments provided by the user into the command's
     * internal state.
     */
    @Override
    protected CommandParseStatus handleParse(String userInput) {
        Matcher matcher = CommandConstants.USE_COMMAND_PATTERN.matcher(userInput);

        if (matcher.matches()) {
            itemIdentifiers = splitAndDedupe(matcher.group(1), ",");
            fixtureIdentifier = matcher.group(2).strip();

            if (itemIdentifiers.isEmpty() || fixtureIdentifier.isBlank()) {
                return CommandParseStatus.WRONG_SYNTAX;
            }

            return CommandParseStatus.SUCCESS;
        } else if (userInput.startsWith(CommandConstants.USE_COMMAND_START)) {
            return CommandParseStatus.WRONG_SYNTAX;
        } else {
            return CommandParseStatus.NOT_RECOGNIZED;
        }
    }

    @Override
    public String execute() {
        return game.getCurrentLevel().getPlayer().useOn(fixtureIdentifier, itemIdentifiers);
    }
}
