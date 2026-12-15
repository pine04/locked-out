package command;

import game.Game;
import game.Level;
import game.Player;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class MoveCommandTest {
    @Mock
    private Player player;
    @Mock
    private Level level;
    @Mock
    private Game game;
    private MoveCommand command;

    @Before
    public void setUp() throws Exception {
        command = new MoveCommand(game);
        when(game.getCurrentLevel()).thenReturn(level);
        when(level.getPlayer()).thenReturn(player);
    }

    @Test
    public void givenCorrectCommand_whenParseAndExecute_shouldExecuteWithCorrectParameters() {
        CommandParseStatus status = command.parse("move to kitchen");
        command.execute();

        assertEquals(CommandParseStatus.SUCCESS, status);
        verify(player).moveTo("kitchen");
    }

    @Test
    public void givenCorrectCapitalizedCommand_whenParseAndExecute_shouldExecuteWithCorrectParameters() {
        CommandParseStatus status = command.parse("mOVE to KitChEN");
        command.execute();

        assertEquals(CommandParseStatus.SUCCESS, status);
        verify(player).moveTo("kitchen");
    }

    @Test
    public void givenWrongSyntaxCommand_whenParse_shouldReturnWrongSyntaxStatus() {
        CommandParseStatus status = command.parse("move too kitchen");

        assertEquals(CommandParseStatus.WRONG_SYNTAX, status);
    }

    @Test
    public void givenCommandWithNoLocationArgument_whenParse_shouldReturnWrongSyntaxStatus() {
        CommandParseStatus status = command.parse("move to");

        assertEquals(CommandParseStatus.WRONG_SYNTAX, status);
    }

    @Test
    public void givenCommandWithEmptyLocationArgument_whenParse_shouldReturnWrongSyntaxStatus() {
        CommandParseStatus status = command.parse("move to      ");

        assertEquals(CommandParseStatus.WRONG_SYNTAX, status);
    }

    @Test
    public void givenCorrectCommandWithSpaces_whenParseAndExecute_shouldExecuteWithCorrectlyTrimmedParameters() {
        CommandParseStatus status = command.parse("   move     to    kitchen");
        command.execute();

        assertEquals(CommandParseStatus.SUCCESS, status);
        verify(player).moveTo("kitchen");
    }

    @Test
    public void givenIncorrectCommandStartingWithPickUp_whenParse_shouldReturnWrongSyntaxStatus() {
        CommandParseStatus status = command.parse("move toupasdasdasd");

        assertEquals(CommandParseStatus.WRONG_SYNTAX, status);
    }

    @Test
    public void givenUnknownCommand_whenParse_shouldReturnNotRecognizedStatus() {
        CommandParseStatus status = command.parse("head to kitchen");

        assertEquals(CommandParseStatus.NOT_RECOGNIZED, status);
    }

    @Test
    public void givenMoveCommand_whenCallGetSyntax_shouldReturnCorrectSyntax() {
        String syntax = command.getSyntax();

        assertEquals(CommandConstants.MOVE_COMMAND_SYNTAX, syntax);
    }

    @Test
    public void givenMoveCommand_whenCallGetDescription_shouldReturnCorrectDescription() {
        String description = command.getDescription();

        assertEquals(CommandConstants.MOVE_COMMAND_DESCRIPTION, description);
    }
}