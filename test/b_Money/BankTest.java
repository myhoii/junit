package b_Money;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class BankTest {

    Currency SEK, DKK;
    Bank SweBank, Nordea, DanskeBank;

    @Before
    public void setUp() throws Exception {
        DKK = new Currency("DKK", 0.20);
        SEK = new Currency("SEK", 0.15);

        SweBank = new Bank("SweBank", SEK);
        Nordea = new Bank("Nordea", SEK);
        DanskeBank = new Bank("DanskeBank", DKK);

        SweBank.openAccount("Ulrika");
        SweBank.openAccount("Bob");
        Nordea.openAccount("Bob");
        DanskeBank.openAccount("Gertrud");
    }

    @Test
    public void testGetName() {
        assertEquals("SweBank", SweBank.getName());
        assertEquals("Nordea", Nordea.getName());
    }

    @Test
    public void testGetCurrency() {
        assertEquals(SEK, SweBank.getCurrency());
        assertEquals(DKK, DanskeBank.getCurrency());
    }

    @Test
    public void testOpenAccount() throws Exception {
        SweBank.openAccount("Alice");

        assertEquals(
                0,
                SweBank.getBalance("Alice").intValue()
        );
    }

    @Test
    public void testDeposit() throws Exception {
        SweBank.deposit(
                "Ulrika",
                new Money(500, SEK)
        );

        assertEquals(
                500,
                SweBank.getBalance("Ulrika").intValue()
        );
    }

    @Test
    public void testWithdraw() throws Exception {
        SweBank.deposit(
                "Ulrika",
                new Money(1000, SEK)
        );

        SweBank.withdraw(
                "Ulrika",
                new Money(300, SEK)
        );

        assertEquals(
                700,
                SweBank.getBalance("Ulrika").intValue()
        );
    }

    @Test
    public void testGetBalance() throws Exception {
        SweBank.deposit(
                "Bob",
                new Money(800, SEK)
        );

        assertEquals(
                800,
                SweBank.getBalance("Bob").intValue()
        );
    }

    @Test
    public void testTransfer() throws Exception {
        SweBank.deposit(
                "Ulrika",
                new Money(1000, SEK)
        );

        SweBank.transfer(
                "Ulrika",
                Nordea,
                "Bob",
                new Money(400, SEK)
        );

        assertEquals(
                600,
                SweBank.getBalance("Ulrika").intValue()
        );

        assertEquals(
                400,
                Nordea.getBalance("Bob").intValue()
        );
    }

    @Test
    public void testTimedPayment() throws Exception {
        SweBank.deposit(
                "Ulrika",
                new Money(1000, SEK)
        );

        SweBank.addTimedPayment(
                "Ulrika",
                "pay1",
                1,
                0,
                new Money(200, SEK),
                Nordea,
                "Bob"
        );

        SweBank.tick();

        assertEquals(
                800,
                SweBank.getBalance("Ulrika").intValue()
        );

        assertEquals(
                200,
                Nordea.getBalance("Bob").intValue()
        );
    }
}
