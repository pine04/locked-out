package command;

import game.Game;

import java.util.regex.Matcher;

/**
 * A class representing the talk operation, which lets the player talk to a character.
 *
 * @author Quang Tung Ta
 */
public class TalkCommand extends Command {
    private String characterIdentifier;

    public TalkCommand(Game game) {
        super(game);
    }

    @Override
    public String getSyntax() {
        return CommandConstants.TALK_TO_COMMAND_SYNTAX;
    }

    @Override
    public String getDescription() {
        return CommandConstants.TALK_TO_COMMAND_DESCRIPTION;
    }

    /**
     * {@inheritDoc}
     * <p>
     * This operation saves the character identifier argument provided by the user into the command's internal state.
     */
    @Override
    protected CommandParseStatus handleParse(String userInput) {
        Matcher matcher = CommandConstants.TALK_TO_COMMAND_PATTERN.matcher(userInput);

        if (matcher.matches()) {
            characterIdentifier = matcher.group(1);
            return CommandParseStatus.SUCCESS;
        } else if (userInput.startsWith(CommandConstants.TALK_TO_COMMAND_START)) {
            return CommandParseStatus.WRONG_SYNTAX;
        } else {
            return CommandParseStatus.NOT_RECOGNIZED;
        }
    }

    @Override
    public String execute() {
        return game.getCurrentLevel().getPlayer().talkTo(characterIdentifier);
    }
}
