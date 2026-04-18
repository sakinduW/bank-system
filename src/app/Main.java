package app;

import model.Account;
import service.BankService;

public class Main {
    public static void main(String[] args) {
        BankService bank = new BankService();

        bank.addAccount(new Account(1, "Kamal", 1000.0));
        bank.addAccount(new Account(2, "Nimal", 500.0));
        bank.addAccount(new Account(3, "Sakindu", 2500.0));

        bank.displayAll();

        bank.deposit(1, 500.0);
        bank.withdraw(2, 200.0);
        bank.withdraw(3, 9999.0); // should fail

        bank.displayAll();
    }
}