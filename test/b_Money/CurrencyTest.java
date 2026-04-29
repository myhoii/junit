package b_Money;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class CurrencyTest {

    Currency SEK, DKK, EUR;

    @Before
    public void setUp() throws Exception {
        // setup currency
        SEK = new Currency("SEK", 0.15);
        DKK = new Currency("DKK", 0.20);
        EUR = new Currency("EUR", 1.5);
    }

    @Test
    public void testGetName() {
        assertEquals("SEK", SEK.getName());
        assertEquals("DKK", DKK.getName());
        assertEquals("EUR", EUR.getName());
    }

    @Test
    public void testGetRate() {
        assertEquals(0.15, SEK.getRate(), 0.0001);
        assertEquals(0.20, DKK.getRate(), 0.0001);
        assertEquals(1.5, EUR.getRate(), 0.0001);
    }

    @Test
    public void testSetRate() {
        SEK.setRate(0.30);

        assertEquals(
                0.30,
                SEK.getRate(),
                0.0001
        );
    }

    @Test
    public void testGlobalValue() {
        // 100 SEK -> universal
        assertEquals(
                15,
                (int) SEK.universalValue(100)
        );

        // 100 DKK -> universal
        assertEquals(
                20,
                (int) DKK.universalValue(100)
        );
    }

    @Test
    public void testValueInThisCurrency() {

        // đổi 100 DKK sang SEK
        int result = SEK.valueInThisCurrency(
                100,
                DKK
        );

        // 100 * 0.20 = 20 universal
        // 20 / 0.15 = 133 SEK
        assertEquals(133, result);

        // đổi 100 EUR sang DKK
        int result2 = DKK.valueInThisCurrency(
                100,
                EUR
        );

        assertEquals(
                (int)((100 * 1.5) / 0.20),
                result2
        );
    }
}
