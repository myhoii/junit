package b_Money;

import java.util.Hashtable;
import java.util.Map;

public class Bank {

    private Hashtable<String, Account> accountlist =
            new Hashtable<>();

    private String name;
    private Currency currency;

    Bank(String name, Currency currency) {
        this.name = name;
        this.currency = currency;
    }

    public String getName() {
        return name;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void openAccount(String accountid)
            throws AccountExistsException {

        if (accountlist.containsKey(accountid)) {
            throw new AccountExistsException();
        } else {
            accountlist.put(
                    accountid,
                    new Account(accountid, currency)
            );
        }
    }

    public void deposit(String accountid, Money money)
            throws AccountDoesNotExistException {

        if (!accountlist.containsKey(accountid)) {
            throw new AccountDoesNotExistException();
        } else {
            accountlist.get(accountid).deposit(money);
        }
    }

    public void withdraw(String accountid, Money money)
            throws AccountDoesNotExistException {

        if (!accountlist.containsKey(accountid)) {
            throw new AccountDoesNotExistException();
        } else {
            accountlist.get(accountid).withdraw(money);
        }
    }

    public Integer getBalance(String accountid)
            throws AccountDoesNotExistException {

        if (!accountlist.containsKey(accountid)) {
            throw new AccountDoesNotExistException();
        }

        return accountlist.get(accountid)
                .getBalance()
                .getAmount();
    }

    public void transfer(
            String fromaccount,
            Bank tobank,
            String toaccount,
            Money amount
    ) throws AccountDoesNotExistException {

        if (!accountlist.containsKey(fromaccount)
                || !tobank.accountlist.containsKey(toaccount)) {

            throw new AccountDoesNotExistException();
        }

        accountlist.get(fromaccount).withdraw(amount);
        tobank.accountlist.get(toaccount).deposit(amount);
    }

    public void transfer(
            String fromaccount,
            String toaccount,
            Money amount
    ) throws AccountDoesNotExistException {

        transfer(fromaccount, this, toaccount, amount);
    }

    public void addTimedPayment(
            String accountid,
            String payid,
            Integer interval,
            Integer next,
            Money amount,
            Bank tobank,
            String toaccount
    ) {
        accountlist.get(accountid).addTimedPayment(
                payid,
                interval,
                next,
                amount,
                tobank,
                toaccount
        );
    }

    public void removeTimedPayment(
            String accountid,
            String id
    ) {
        accountlist.get(accountid)
                .removeTimedPayment(id);
    }

    public void tick() {
        for (Account account : accountlist.values()) {
            account.tick();
        }
    }

    public Map<String, Account> getAccountlist() {
        return accountlist;
    }
}
