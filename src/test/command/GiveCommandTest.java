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
public class GiveCommandTest {
    @Mock
    private Player player;
    @Mock
    private Level level;
    @Mock
    private Game game;
    private GiveCommand command;

    @Before
    public void setUp() throws Exception {
        command = new GiveCommand(game);
        when(game.getCurrentLevel()).thenReturn(level);
        when(level.getPlayer()).thenReturn(player);
    }

    @Test
    public void givenCorrectCommand_whenParseAndExecute_shouldExecuteWithCorrectParameters() {
        CommandParseStatus status = command.parse("give ring, bottle -> Alex");
        command.execute();

        assertEquals(CommandParseStatus.SUCCESS, status);
        verify(player).give("alex", List.of("ring", "bottle"));
    }

    @Test
    public void givenCorrectCapitalizedCommand_whenParseAndExecute_shouldExecuteWithCorrectParameters() {
        CommandParseStatus status = command.parse("GiVE RIng, botTLe -> AlEX");
        command.execute();

        assertEquals(CommandParseStatus.SUCCESS, status);
        verify(player).give("alex", List.of("ring", "bottle"));
    }

    @Test
    public void givenWrongSyntaxCommand_whenParse_shouldReturnWrongSyntaxStatus() {
        CommandParseStatus status = command.parse("give ring, bottle to Alex");

        assertEquals(CommandParseStatus.WRONG_SYNTAX, status);
    }

    @Test
    public void givenCommandWithNoItemArgument_whenParse_shouldReturnWrongSyntaxStatus() {
        CommandParseStatus status = command.parse("give    -> Alex");

        assertEquals(CommandParseStatus.WRONG_SYNTAX, status);
    }

    @Test
    public void givenCommandWithNoCharacterArgument_whenParse_shouldReturnWrongSyntaxStatus() {
        CommandParseStatus status = command.parse("give ring ->   ");

        assertEquals(CommandParseStatus.WRONG_SYNTAX, status);
    }

    @Test
    public void givenCommandWithEmptyItemIds_whenParse_shouldReturnWrongSyntaxStatus() {
        CommandParseStatus status = command.parse("give   ,   ,  , -> Alex");

        assertEquals(CommandParseStatus.WRONG_SYNTAX, status);
    }

    @Test
    public void givenCommandWithDuplicateItemIds_whenParse_shouldExecuteWithDedupedIds() {
        CommandParseStatus status = command.parse("give ring,ring,RiNG  ,  RIng, rING -> Alex");
        command.execute();

        assertEquals(CommandParseStatus.SUCCESS, status);
        verify(player).give("alex", List.of("ring"));
    }

    @Test
    public void givenCorrectCommandWithSpaces_whenParseAndExecute_shouldExecuteWithCorrectlyTrimmedParameters() {
        CommandParseStatus status = command.parse("   give    ring,    bottle     , phone      ->     Alex        ");
        command.execute();

        assertEquals(CommandParseStatus.SUCCESS, status);
        verify(player).give("alex", List.of("ring", "bottle", "phone"));
    }

    @Test
    public void givenCommandWithSomeBlankItemIds_whenParseAndExecute_shouldExecuteWithNoBlankParameters() {
        CommandParseStatus status = command.parse("give ring, , bottle -> Alex");
        command.execute();

        assertEquals(CommandParseStatus.SUCCESS, status);
        verify(player).give("alex", List.of("ring", "bottle"));
    }

    @Test
    public void givenIncorrectCommandStartingWithGive_whenParse_shouldReturnWrongSyntaxStatus() {
        CommandParseStatus status = command.parse("giveasdasdasd");

        assertEquals(CommandParseStatus.WRONG_SYNTAX, status);
    }

    @Test
    public void givenUnknownCommand_whenParse_shouldReturnNotRecognizedStatus() {
        CommandParseStatus status = command.parse("hand ring, bottle to Alex");

        assertEquals(CommandParseStatus.NOT_RECOGNIZED, status);
    }

    @Test
    public void givenGiveCommand_whenCallGetSyntax_shouldReturnCorrectSyntax() {
        String syntax = command.getSyntax();

        assertEquals(CommandConstants.GIVE_COMMAND_SYNTAX, syntax);
    }

    @Test
    public void givenGiveCommand_whenCallGetDescription_shouldReturnCorrectDescription() {
        String description = command.getDescription();

        assertEquals(CommandConstants.GIVE_COMMAND_DESCRIPTION, description);
    }
}