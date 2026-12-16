package finledger;

public class Money {

    private long cents;
    private String currency;

    public Money(long cents, String currency) {
        this.cents = cents;
        this.currency = currency;
    }

    public static Money ofEuros(long euros, long cents, String currency) {
        long total = euros * 100 + cents;
        return new Money(total, currency);
    }

    public Money add(Money other) {
        long total = cents + other.cents;
        return new Money(total, this.currency);
    }

    public Money subtract(Money other) {
        long total = cents - other.cents;
        return new Money(total, this.currency);
    }

    public String format() {
        long whole = cents / 100;
        long rest = cents % 100;
        return String.format("%d.%02d %s", whole, rest, currency);
    }

}
