package game;

import command.Command;
import command.CommandParseResult;
import command.CommandParseStatus;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;
import java.util.Optional;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class CommandParserTest {
    @Mock
    private Command command;
    private CommandParser commandParser;

    @Before
    public void setUp() {
        commandParser = new CommandParser();
    }

    @Test
    public void givenCommandParser_whenCallRegisterCommandAndGetRegisteredCommands_shouldReturnCommandList() {
        commandParser.registerCommand(command);

        assertEquals(List.of(command), commandParser.getRegisteredCommands());
    }

    @Test
    public void givenOneCommandParsesSuccessful_whenCallParse_shouldReturnSuccessParseResult() {
        commandParser.registerCommand(command);
        when(command.parse("abc")).thenReturn(CommandParseStatus.SUCCESS);
        CommandParseResult result = commandParser.parse("abc");

        assertEquals(CommandParseStatus.SUCCESS, result.status());
        assertEquals(Optional.of(command), result.command());
    }

    @Test
    public void givenCommandWrongSyntax_whenCallParse_shouldReturnWrongSyntaxParseResult() {
        commandParser.registerCommand(command);
        when(command.parse("abc")).thenReturn(CommandParseStatus.WRONG_SYNTAX);
        CommandParseResult result = commandParser.parse("abc");

        assertEquals(CommandParseStatus.WRONG_SYNTAX, result.status());
        assertTrue(result.command().isEmpty());
    }

    @Test
    public void givenCommandNotRecognized_whenCallParse_shouldReturnNotRecognizedParseResult() {
        commandParser.registerCommand(command);
        when(command.parse("abc")).thenReturn(CommandParseStatus.NOT_RECOGNIZED);
        CommandParseResult result = commandParser.parse("abc");

        assertEquals(CommandParseStatus.NOT_RECOGNIZED, result.status());
        assertTrue(result.command().isEmpty());
    }
}