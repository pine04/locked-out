package game;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.verify;

@RunWith(MockitoJUnitRunner.class)
public class FixtureTest {
    @Mock
    private ExchangeTable exchangeTable;
    private Fixture fixture;

    @Before
    public void setup() {
        fixture = new Fixture("id", "name", exchangeTable);
    }

    @Test
    public void givenFixture_whenCallInteract_shouldDelegateToTable() {
        fixture.interact(List.of());

        verify(exchangeTable).exchange(List.of());
    }

    @Test
    public void givenFixture_whenCallGetIdentifier_shouldReturnIdentifier() {
        assertEquals("id", fixture.getIdentifier());
    }

    @Test
    public void givenFixture_whenCallGetName_shouldReturnName() {
        assertEquals("name", fixture.getName());
    }
}