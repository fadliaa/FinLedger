package finledger;

public class BankAccount {

    private String owner;
    private String iban;
    private Money balance;

    public BankAccount(String owner, String iban, Money balance) {
        this.owner = owner;
        this.iban = iban;
        this.balance = balance;
    }

    public void deposit(Money amount) {
        balance = balance.add(amount);
    }

    public void withdraw(Money amount) {
        balance = balance.subtract(amount);
    }

    public void transferTo(BankAccount target, Money amount) {
        this.withdraw(amount);
        target.deposit(amount);
    }

    public String summary() {
        return this.owner + " (" + this.iban + "): " + this.balance.format();
    }

}
