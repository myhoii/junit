package b_Money;

public class Money implements Comparable<Money> {

    private int amount;
    private Currency currency;

    Money(Integer amount, Currency currency) {
        this.amount = amount;
        this.currency = currency;
    }

    public Integer getAmount() {
        return amount;
    }

    public Currency getCurrency() {
        return currency;
    }

    @Override
    public String toString() {
        return amount + " " + currency.getName();
    }

    public Integer universalValue() {
        return currency.universalValue(amount);
    }

    // FIX equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Money other = (Money) obj;

        return this.universalValue()
                .equals(other.universalValue());
    }

    public Money add(Money other) {
        int convertedAmount = currency.valueInThisCurrency(
                other.getAmount(),
                other.getCurrency()
        );

        return new Money(
                amount + convertedAmount,
                currency
        );
    }

    public Money sub(Money other) {
        int convertedAmount = currency.valueInThisCurrency(
                other.getAmount(),
                other.getCurrency()
        );

        return new Money(
                amount - convertedAmount,
                currency
        );
    }

    public Boolean isZero() {
        return amount == 0;
    }

    public Money negate() {
        return new Money(-amount, currency);
    }

    @Override
    public int compareTo(Money other) {
        return this.universalValue()
                .compareTo(other.universalValue());
    }

    @Override
    public int hashCode() {
        return universalValue().hashCode();
    }
}