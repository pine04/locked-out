package command;

import game.CommandParser;
import game.Game;

import java.util.stream.Collectors;

/**
 * A class representing the help operation, which describes a list of commands that can be issued by the player.
 *
 * @author Quang Tung Ta
 */
public class HelpCommand extends Command {
    private final CommandParser commandParser;

    public HelpCommand(Game game, CommandParser commandParser) {
        super(game);
        this.commandParser = commandParser;
    }

    @Override
    public String getSyntax() {
        return CommandConstants.HELP_COMMAND_SYNTAX;
    }

    @Override
    public String getDescription() {
        return CommandConstants.HELP_COMMAND_DESCRIPTION;
    }

    @Override
    public CommandParseStatus handleParse(String userInput) {
        if (userInput.equals(CommandConstants.HELP_COMMAND_SYNTAX)) {
            return CommandParseStatus.SUCCESS;
        } else if (userInput.startsWith(CommandConstants.HELP_COMMAND_SYNTAX)) {
            return CommandParseStatus.WRONG_SYNTAX;
        } else {
            return CommandParseStatus.NOT_RECOGNIZED;
        }
    }

    @Override
    public String execute() {
        return commandParser.getRegisteredCommands()
                .stream()
                .map(command -> String.format("%s - %s", command.getSyntax(), command.getDescription()))
                .collect(Collectors.joining("\n"));
    }
}
