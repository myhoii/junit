package b_Money;

import static org.junit.Assert.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

public class MoneyTest {

    private List<Money> listMoney = new ArrayList<>();

    @Before
    public void setUp() throws Exception {
        readFile();
    }

    // đọc dữ liệu từ file CSV
    public void readFile() throws Exception {
        BufferedReader br = new BufferedReader(
                new FileReader("C:\\Users\\My Hoi\\eclipse-workspace\\junit\\test\\data\\Money.csv")
        );

        String line;
        br.readLine(); // bỏ header

        while ((line = br.readLine()) != null) {
            String[] data = line.split(";");

            int amount = Integer.parseInt(data[0]);
            String currencyName = data[1];
            double rate = Double.parseDouble(data[2]);

            Currency currency = new Currency(currencyName, rate);
            Money money = new Money(amount, currency);

            listMoney.add(money);
        }

        br.close();
    }

    @Test
    public void testGetAmount() {
        for (Money m : listMoney) {
            assertNotNull(m.getAmount());
        }
    }

    @Test
    public void testGetCurrency() {
        for (Money m : listMoney) {
            assertNotNull(m.getCurrency());
        }
    }

    @Test
    public void testToString() {
        for (Money m : listMoney) {
            assertNotNull(m.toString());
            assertFalse(m.toString().trim().isEmpty());
        }
    }

    @Test
    public void testGlobalValue() {
        for (Money m : listMoney) {

            int expected = (int)(
                    m.getAmount() * m.getCurrency().getRate()
            );

            assertEquals(
                    expected,
                    m.universalValue().intValue()
            );
        }
    }

    @Test
    public void testAdd() {
        for (int i = 0; i < listMoney.size() - 1; i++) {

            Money a = listMoney.get(i);
            Money b = listMoney.get(i + 1);

            Money result = a.add(b);

            int converted =
                    a.getCurrency().valueInThisCurrency(
                            b.getAmount(),
                            b.getCurrency()
                    );

            assertEquals(
                    a.getAmount() + converted,
                    result.getAmount().intValue()
            );

            assertEquals(
                    a.getCurrency().getName(),
                    result.getCurrency().getName()
            );
        }
    }

    @Test
    public void testSub() {
        for (int i = 0; i < listMoney.size() - 1; i++) {

            Money a = listMoney.get(i);
            Money b = listMoney.get(i + 1);

            Money result = a.sub(b);

            int converted =
                    a.getCurrency().valueInThisCurrency(
                            b.getAmount(),
                            b.getCurrency()
                    );

            assertEquals(
                    a.getAmount() - converted,
                    result.getAmount().intValue()
            );

            assertEquals(
                    a.getCurrency().getName(),
                    result.getCurrency().getName()
            );
        }
    }

    @Test
    public void testIsZero() {
        for (Money m : listMoney) {

            if (m.getAmount() == 0) {
                assertTrue(m.isZero());
            } else {
                assertFalse(m.isZero());
            }
        }
    }

    @Test
    public void testNegate() {
        for (Money m : listMoney) {

            assertEquals(
                    -m.getAmount().intValue(),
                    m.negate().getAmount().intValue()
            );
        }
    }

    @Test
    public void testCompareTo() {
        for (int i = 0; i < listMoney.size() - 1; i++) {

            Money a = listMoney.get(i);
            Money b = listMoney.get(i + 1);

            int valueA = a.universalValue();
            int valueB = b.universalValue();

            if (valueA == valueB) {
                assertEquals(0, a.compareTo(b));
            }
            else if (valueA > valueB) {
                assertTrue(a.compareTo(b) > 0);
            }
            else {
                assertTrue(a.compareTo(b) < 0);
            }
        }
    }
}
