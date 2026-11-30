package command;

import game.Game;

public class LookCommand extends Command {
    public LookCommand(Game game) {
        super(game);
    }

    @Override
    public String getSyntax() {
        return CommandConstants.LOOK_COMMAND_SYNTAX;
    }

    @Override
    public String getDescription() {
        return CommandConstants.LOOK_COMMAND_DESCRIPTION;
    }

    @Override
    protected CommandParseStatus parse(String userInput) {
        if (userInput.equals(CommandConstants.LOOK_COMMAND_SYNTAX)) {
            return CommandParseStatus.SUCCESS;
        } else if (userInput.startsWith(CommandConstants.LOOK_COMMAND_SYNTAX)) {
            return CommandParseStatus.WRONG_SYNTAX;
        } else {
            return CommandParseStatus.NOT_RECOGNIZED;
        }
    }

    @Override
    public String execute() {
        return game.getCurrentLevel().getPlayer().look();
    }
}
