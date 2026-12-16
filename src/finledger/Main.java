package finledger;

public class Main {
    public static void main(String[] args) {
        Money opening = Money.ofEuros(100, 0, "EUR");
        BankAccount alice = new BankAccount("Alice", "DE89-001", opening);
        BankAccount bob   = new BankAccount("Bob",   "DE89-002", Money.ofEuros(25, 50, "EUR"));

        Money rent = Money.ofEuros(40, 5, "EUR");
        alice.transferTo(bob, rent);
        bob.deposit(Money.ofEuros(10, 0, "EUR"));

        System.out.println(alice.summary());       // Expected: Alice (DE89-001): 59.95 EUR
        System.out.println(bob.summary());         // Expected: Bob (DE89-002): 75.55 EUR
        System.out.println(opening.format());      // Expected: 100.00 EUR (must stay unchanged!)
    }
}
