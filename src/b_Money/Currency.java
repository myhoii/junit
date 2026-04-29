package b_Money;

public class Currency {

    private String name;
    private Double rate;

    /**
     * Constructor
     */
    Currency(String name, Double rate) {
        this.name = name;
        this.rate = rate;
    }

    /**
     * Convert money to universal value
     */
    public Integer universalValue(Integer amount) {
        return (int) (amount * rate);
    }

    /**
     * Get currency name
     */
    public String getName() {
        return name;
    }

    /**
     * Get exchange rate
     */
    public Double getRate() {
        return rate;
    }

    /**
     * Update exchange rate
     */
    public void setRate(Double rate) {
        this.rate = rate;
    }

    /**
     * Convert other currency to this currency
     */
    public Integer valueInThisCurrency(
            Integer amount,
            Currency othercurrency
    ) {

        double universal =
                amount * othercurrency.getRate();

        return (int) (universal / this.rate);
    }
}