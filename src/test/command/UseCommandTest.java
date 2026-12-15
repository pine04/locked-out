package command;

import game.Game;
import game.Level;
import game.Player;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class UseCommandTest {
    @Mock
    private Player player;
    @Mock
    private Level level;
    @Mock
    private Game game;
    private UseCommand command;

    @Before
    public void setUp() throws Exception {
        command = new UseCommand(game);
        when(game.getCurrentLevel()).thenReturn(level);
        when(level.getPlayer()).thenReturn(player);
    }

    @Test
    public void givenCorrectCommand_whenParseAndExecute_shouldExecuteWithCorrectParameters() {
        CommandParseStatus status = command.parse("use pizza base, pepperoni -> oven");
        command.execute();

        assertEquals(CommandParseStatus.SUCCESS, status);
        verify(player).useOn("oven", List.of("pizza base", "pepperoni"));
    }

    @Test
    public void givenCorrectCapitalizedCommand_whenParseAndExecute_shouldExecuteWithCorrectParameters() {
        CommandParseStatus status = command.parse("USe pizZA BASe, pEPPEroni -> OVEN");
        command.execute();

        assertEquals(CommandParseStatus.SUCCESS, status);
        verify(player).useOn("oven", List.of("pizza base", "pepperoni"));
    }

    @Test
    public void givenWrongSyntaxCommand_whenParse_shouldReturnWrongSyntaxStatus() {
        CommandParseStatus status = command.parse("use pizza base, pepperoni on oven");

        assertEquals(CommandParseStatus.WRONG_SYNTAX, status);
    }

    @Test
    public void givenCommandWithNoItemArgument_whenParse_shouldReturnWrongSyntaxStatus() {
        CommandParseStatus status = command.parse("use    -> oven");

        assertEquals(CommandParseStatus.WRONG_SYNTAX, status);
    }

    @Test
    public void givenCommandWithNoCharacterArgument_whenParse_shouldReturnWrongSyntaxStatus() {
        CommandParseStatus status = command.parse("use pizza base ->   ");

        assertEquals(CommandParseStatus.WRONG_SYNTAX, status);
    }

    @Test
    public void givenCommandWithEmptyItemIds_whenParse_shouldReturnWrongSyntaxStatus() {
        CommandParseStatus status = command.parse("use   ,   ,  , -> oven");

        assertEquals(CommandParseStatus.WRONG_SYNTAX, status);
    }

    @Test
    public void givenCommandWithDuplicateItemIds_whenParse_shouldExecuteWithDedupedIds() {
        CommandParseStatus status = command.parse("use ring,ring,RiNG  ,  RIng, rING -> oven");
        command.execute();

        assertEquals(CommandParseStatus.SUCCESS, status);
        verify(player).useOn("oven", List.of("ring"));
    }

    @Test
    public void givenCorrectCommandWithSpaces_whenParseAndExecute_shouldExecuteWithCorrectlyTrimmedParameters() {
        CommandParseStatus status =
                command.parse("   use    pizza base,    tomato    sauce     , pepperoni      ->     oven        ");
        command.execute();

        assertEquals(CommandParseStatus.SUCCESS, status);
        verify(player).useOn("oven", List.of("pizza base", "tomato sauce", "pepperoni"));
    }

    @Test
    public void givenCommandWithSomeBlankItemIds_whenParseAndExecute_shouldExecuteWithNoBlankParameters() {
        CommandParseStatus status = command.parse("use pizza base, ,pepperoni  -> oven");
        command.execute();

        assertEquals(CommandParseStatus.SUCCESS, status);
        verify(player).useOn("oven", List.of("pizza base", "pepperoni"));
    }

    @Test
    public void givenIncorrectCommandStartingWithUse_whenParse_shouldReturnWrongSyntaxStatus() {
        CommandParseStatus status = command.parse("useasdasdasd");

        assertEquals(CommandParseStatus.WRONG_SYNTAX, status);
    }

    @Test
    public void givenUnknownCommand_whenParse_shouldReturnNotRecognizedStatus() {
        CommandParseStatus status = command.parse("cook pizza base, pepperoni -> oven");

        assertEquals(CommandParseStatus.NOT_RECOGNIZED, status);
    }

    @Test
    public void givenUseCommand_whenCallGetSyntax_shouldReturnCorrectSyntax() {
        String syntax = command.getSyntax();

        assertEquals(CommandConstants.USE_COMMAND_SYNTAX, syntax);
    }

    @Test
    public void givenUseCommand_whenCallGetDescription_shouldReturnCorrectDescription() {
        String description = command.getDescription();

        assertEquals(CommandConstants.USE_COMMAND_DESCRIPTION, description);
    }
}