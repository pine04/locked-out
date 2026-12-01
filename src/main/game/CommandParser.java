package game;

import command.Command;
import command.CommandParseResult;
import command.CommandParseStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * The CommandParser class is responsible for turning the raw input entered by the user into a command. The types of
 * commands it supports are stored inside a command registry. A command must be registered for it to be parsed.
 *
 * @author Quang Tung Ta
 */
public class CommandParser {
    /**
     * The list of registered commands.
     */
    private final List<Command> commandRegistry;

    /**
     * Constructs a new command parser object with no registered commands.
     */
    public CommandParser() {
        commandRegistry = new ArrayList<>();
    }

    /**
     * Returns the list of registered commands.
     *
     * @return The list of registered commands.
     */
    public List<Command> getRegisteredCommands() {
        return List.copyOf(commandRegistry);
    }

    /**
     * Registers a new command.
     *
     * @param command The command to register.
     */
    public void registerCommand(Command command) {
        commandRegistry.add(command);
    }

    /**
     * Parses the raw input from the user into a registered command.
     * <p>
     * This method does not contain any parsing logic. Instead, it delegates the parsing to the command objects in the
     * command registry in the order that they are registered. If a command object can successfully parse the input, it
     * is returned inside <code>CommandParseResult</code>.
     * <p>
     * The command object can save the user arguments (such as 'ring' in 'pick up ring') in its internal state, depending
     * on how its parsing logic is defined.
     *
     * @param userInput The raw user input.
     * @return The command parse result, which contains the command object if parsing is successful.
     */
    public CommandParseResult parse(String userInput) {
        for (Command command : commandRegistry) {
            CommandParseStatus status = command.tryParse(userInput);
            if (status == CommandParseStatus.SUCCESS) {
                return new CommandParseResult(CommandParseStatus.SUCCESS, Optional.of(command));
            } else if (status == CommandParseStatus.WRONG_SYNTAX) {
                return new CommandParseResult(CommandParseStatus.WRONG_SYNTAX, Optional.empty());
            }
        }

        return new CommandParseResult(CommandParseStatus.NOT_RECOGNIZED, Optional.empty());
    }
}
