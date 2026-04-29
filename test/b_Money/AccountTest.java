package b_Money;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AccountTest {
//	Currency SEK, DKK;
//	Bank Nordea;
//	Bank DanskeBank;
//	Bank SweBank;
//	Account testAccount;
	
	private Map<String, Account> accountMap = new HashMap<String,Account>();
	private Map<String, Bank> bankMap = new HashMap<>();
	
	@Before
	public void setUp() throws Exception {
//		SEK = new Currency("SEK", 0.15);
//		SweBank = new Bank("SweBank", SEK);
//		SweBank.openAccount("Alice");
//		testAccount = new Account("Hans", SEK);
//		testAccount.deposit(new Money(10000000, SEK));
//
//		SweBank.deposit("Alice", new Money(1000000, SEK));
		readFile();
	}
	public void readFile() throws IOException, AccountExistsException, AccountDoesNotExistException {

	    BufferedReader br = new BufferedReader(
	        new FileReader("C:\\Users\\My Hoi\\eclipse-workspace\\junit\\test\\data\\Account.csv")
	    );

	    String line;
	    br.readLine();

	    while ((line = br.readLine()) != null) {

	        String[] data = line.split(";");

	        int amount = Integer.parseInt(data[0]);
	        String currencyName = data[1];
	        double rate = Double.parseDouble(data[2]);
	        String bankName = data[3];
	        String accountId = data[4];

	        // tạo bank nếu chưa có
	        if (!bankMap.containsKey(bankName)) {
	            bankMap.put(bankName, new Bank(bankName, new Currency(currencyName, rate)));
	        }

	        Bank bank = bankMap.get(bankName);

	        // tạo account nếu chưa có
	        String key = bankName + "_" + accountId;

	        if (!accountMap.containsKey(key)) {
	            bank.openAccount(accountId);
	            accountMap.put(key, bank.getAccountlist().get(accountId));
	        }

	        // nạp tiền
	        bank.deposit(accountId, new Money(amount, bank.getCurrency()));
	    }

	    br.close();
	}
	@Test
	public void testAddRemoveTimedPayment() {
		//fail("Write test case here");
		int i=0;
		 for (Account a : accountMap.values()) {

		        Currency c = a.getBalance().getCurrency();

		        Bank test = new Bank("TestBank", c);
		        try {
		            test.openAccount("target");
		        } catch (Exception e) {}

		        String id = "tp" + i++;

		        a.addTimedPayment(
		            id,
		            2,
		            1,
		            new Money(50, c),
		            test,
		            "target"
		        );

		        assertTrue(a.timedPaymentExists(id));

		        a.removeTimedPayment(id);

		        assertFalse(a.timedPaymentExists(id));
		    }
		}
	
	@Test
	public void testTimedPayment() throws AccountDoesNotExistException, AccountExistsException {
		//fail("Write test case here");
		 for (String key : accountMap.keySet()) {

		        String[] parts = key.split("_");
		        String bankName = parts[0];
		        String accountId = parts[1];

		        Bank bank = bankMap.get(bankName);

		        // tạo account nhận (tránh trùng)
		        String target = accountId + "_target";
		        try {
		            bank.openAccount(target);
		        } catch (Exception e) {}

		        Currency c = bank.getCurrency();

		        // đảm bảo có tiền
		        bank.deposit(accountId, new Money(1000, c));

		        Account acc = accountMap.get(key);

		        String id = "tp_" + key;

		        acc.addTimedPayment(
		            id,
		            2,
		            1,
		            new Money(100, c),
		            bank,
		            target
		        );

		        int beforeA = bank.getBalance(accountId);
		        int beforeB = bank.getBalance(target);

		        // tick 1 -> chưa chuyển
		        bank.tick();
		        assertEquals(beforeA, (int) bank.getBalance(accountId));

		        // tick 2 -> chuyển
		        bank.tick();
		        assertEquals(beforeA - 100, (int) bank.getBalance(accountId));
		        assertEquals(beforeB + 100, (int) bank.getBalance(target));
		    }
	}

	@Test
	public void testAddWithdraw() {
		//fail("Write test case here");
		for (Account a : accountMap.values()) {
			Currency b=a.getBalance().getCurrency();
			int before =a.getBalance().getAmount();
			a.deposit(new Money(100, b));
			a.withdraw(new Money(20, b));
			assertEquals(before+80, (int)(a.getBalance().getAmount()));
			
			
		}
	}
	
	@Test
	public void testGetBalance() {
		//fail("Write test case here");
		for(Account a:accountMap.values()) {
			assertNotNull(a.getBalance());
			assertTrue(a.getBalance().getAmount()>=0);
		}
	}
}