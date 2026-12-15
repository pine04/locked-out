package game;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.verify;

@RunWith(MockitoJUnitRunner.class)
public class CharacterTest {
    @Mock
    private ExchangeTable exchangeTable;

    @Test
    public void givenCharacter_whenCallTalk_shouldReturnDialogue() {
        Character character = characterWithNoExchangeTable();

        assertEquals("dialogue", character.talk());
    }

    @Test
    public void givenCharacterWithNoExchangeTable_whenCallTrade_shouldReturnEmptyResult() {
        Character character = characterWithNoExchangeTable();
        ExchangeResult result = character.trade(List.of());

        assertTrue(result.getRejectedItems().isEmpty());
        assertTrue(result.getConsumedItems().isEmpty());
        assertTrue(result.getReturnedItems().isEmpty());
        assertTrue(result.getRewardedItems().isEmpty());
        assertTrue(result.getWithheldItems().isEmpty());
    }

    @Test
    public void givenCharacterWithExchangeTable_whenCallTrade_shouldDelegateToTable() {
        Character character = characterWithExchangeTable();
        character.trade(List.of());

        verify(exchangeTable).exchange(List.of());
    }

    @Test
    public void givenCharacter_whenCallGetIdentifier_shouldReturnIdentifier() {
        Character character = characterWithNoExchangeTable();

        assertEquals("id", character.getIdentifier());
    }

    @Test
    public void givenCharacter_whenCallGetName_shouldReturnName() {
        Character character = characterWithNoExchangeTable();

        assertEquals("name", character.getName());
    }

    private Character characterWithNoExchangeTable() {
        return new Character("id", "name", "dialogue");
    }

    private Character characterWithExchangeTable() {
        return new Character("id", "name", "dialogue", exchangeTable);
    }
}