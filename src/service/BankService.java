package service;

import model.Account;
import java.util.ArrayList;

public class BankService {
    private ArrayList<Account> accounts = new ArrayList<>();

    public void addAccount(Account a) {
        accounts.add(a);
    }

    public Account findById(int id) {
        for (Account a : accounts) {
            if (a.getId() == id) return a;
        }
        return null;
    }

    public void deposit(int id, double amount) {
        Account a = findById(id);
        if (a != null) {
            a.deposit(amount);
            System.out.println("Deposited $" + amount + " to " + a.getOwner());
        } else {
            System.out.println("Account not found!");
        }
    }

    public void withdraw(int id, double amount) {
        Account a = findById(id);
        if (a != null) {
            if (a.withdraw(amount)) {
                System.out.println("Withdrew $" + amount + " from " + a.getOwner());
            } else {
                System.out.println("Insufficient balance!");
            }
        } else {
            System.out.println("Account not found!");
        }
    }

    public void displayAll() {
        System.out.println("\n===== All Accounts =====");
        for (Account a : accounts) {
            a.display();
        }
        System.out.println("========================\n");
    }
}