package command;

import game.Game;

/**
 * A class representing the inventory operation, which lets the player see what is in their inventory.
 *
 * @author Quang Tung Ta
 */
public class InventoryCommand extends Command {
    public InventoryCommand(Game game) {
        super(game);
    }

    @Override
    public String getSyntax() {
        return CommandConstants.INVENTORY_COMMAND_SYNTAX;
    }

    @Override
    public String getDescription() {
        return CommandConstants.INVENTORY_COMMAND_DESCRIPTION;
    }

    @Override
    protected CommandParseStatus handleParse(String userInput) {
        if (userInput.equals(CommandConstants.INVENTORY_COMMAND_SYNTAX)) {
            return CommandParseStatus.SUCCESS;
        } else if (userInput.startsWith(CommandConstants.INVENTORY_COMMAND_SYNTAX)) {
            return CommandParseStatus.WRONG_SYNTAX;
        } else {
            return CommandParseStatus.NOT_RECOGNIZED;
        }
    }

    @Override
    public String execute() {
        return game.getCurrentLevel().getPlayer().showInventory();
    }
}
