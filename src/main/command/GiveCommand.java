package command;

import game.Game;

import java.util.List;
import java.util.regex.Matcher;

import static utils.StringUtils.splitAndDedupe;

/**
 * A class representing the give operation, which lets the player give one or more items to a character.
 *
 * @author Quang Tung Ta
 */
public class GiveCommand extends Command {
    private List<String> itemIdentifiers;
    private String characterIdentifier;

    public GiveCommand(Game game) {
        super(game);
    }

    @Override
    public String getSyntax() {
        return CommandConstants.GIVE_COMMAND_SYNTAX;
    }

    @Override
    public String getDescription() {
        return CommandConstants.GIVE_COMMAND_DESCRIPTION;
    }

    /**
     * {@inheritDoc}
     * <p>
     * This operation saves the item identifiers and character identifier arguments provided by the user into the
     * command's internal state.
     */
    @Override
    protected CommandParseStatus handleParse(String userInput) {
        Matcher matcher = CommandConstants.GIVE_COMMAND_PATTERN.matcher(userInput);

        if (matcher.matches()) {
            itemIdentifiers = splitAndDedupe(matcher.group(1), ",");
            characterIdentifier = matcher.group(2).strip();

            if (itemIdentifiers.isEmpty() || characterIdentifier.isBlank()) {
                return CommandParseStatus.WRONG_SYNTAX;
            }

            return CommandParseStatus.SUCCESS;
        } else if (userInput.startsWith(CommandConstants.GIVE_COMMAND_START)) {
            return CommandParseStatus.WRONG_SYNTAX;
        } else {
            return CommandParseStatus.NOT_RECOGNIZED;
        }
    }

    @Override
    public String execute() {
        return game.getCurrentLevel().getPlayer().give(characterIdentifier, itemIdentifiers);
    }
}
