package command;

import java.util.Optional;

/**
 * A record containing the result of a parse command operation. It includes the command if parsing is successful and the
 * parse status.
 *
 * @param status  The status of the parse operation.
 * @param command The optional command object.
 * @author Quang Tung Ta
 */
public record CommandParseResult(CommandParseStatus status, Optional<Command> command) {}
