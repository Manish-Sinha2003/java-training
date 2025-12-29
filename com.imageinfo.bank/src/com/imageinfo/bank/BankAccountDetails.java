package com.imageinfo.bank;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Functional interface for filtering bank accounts.
 */
interface PrintFilterAccount {
    /**
     * Filters and prints the given list of bank accounts.
     *
     * @param bank the list of bank accounts to filter
     */
    void printFilterAccount(List<Bank> bank);
}

/**
 * Represents a bank account with a name, balance, and account type.
 */
class Bank {
    /** Account holder's name */
    private String name;

    /** Account balance */
    private double balance;

    /** Type of account (e.g., Saving, Current) */
    private String accountType;

    /**
     * Creates a new Bank account.
     *
     * @param name        the name of the account holder
     * @param balance     the account balance
     * @param accountType the type of the account
     */
    public Bank(String name, double balance, String accountType) {
        this.name = name;
        this.balance = balance;
        this.accountType = accountType;
    }

    /**
     * Gets the account holder's name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the account balance.
     *
     * @return the balance
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Gets the type of account.
     *
     * @return the account type
     */
    public String getAccountType() {
        return accountType;
    }

    /**
     * Compares two bank accounts based on their balance.
     *
     * @param b1 the first bank account
     * @param b2 the second bank account
     * @return a negative integer, zero, or a positive integer
     *         if the first balance is less than, equal to,
     *         or greater than the second
     */
    public static int compareBalance(Bank b1, Bank b2) {
        return Double.compare(b1.getBalance(), b2.getBalance());
    }

    /**
     * Returns a string representation of the bank account.
     *
     * @return the string representation
     */
    @Override
    public String toString() {
        return "Bank [name=" + name + ", balance=" + balance + ", accountType=" + accountType + "]";
    }
}

/**
 * Demonstrates bank account details such as sorting, filtering,
 * and printing using functional programming concepts.
 */
public class BankAccountDetails {

    /**
     * Prints the elements of a list.
     *
     * @param <T>  the type of elements in the list
     * @param list the list to print
     */
    public static <T> void printList(List<T> list) {
        list.forEach(System.out::println);
    }

    /**
     * Main method to demonstrate sorting, filtering,
     * and printing bank accounts.
     *
     * @param agr command-line arguments
     */
    public static void main(String agr[]) {

        List<Bank> bank = new ArrayList<>();

        String savingAccount = "Saving account";
        bank.add(new Bank("Manish", 5000.53, savingAccount));
        bank.add(new Bank("Rahul", 15000.53, "Current account"));
        bank.add(new Bank("Aman", 500.00, savingAccount));
        bank.add(new Bank("Krishan", 50000.001, savingAccount));

        // 1. Sorting by Balance
        Collections.sort(bank, Bank::compareBalance);
        printList(bank);

        System.out.println("=============================");

        // 2. Filter account by account type
        ArrayList<Bank> filteredAccount = new ArrayList<>();

        PrintFilterAccount pfa = (list) -> {
            list.forEach(s -> {
                if (s.getAccountType().equals(savingAccount))
                    filteredAccount.add(s);
            });
        };

        pfa.printFilterAccount(bank);
        printList(filteredAccount);

        System.out.println("=============================");

        // 3. Filter account by balance > 15000
        ArrayList<Bank> filteredBalance = new ArrayList<>();
        bank.forEach(s -> {
            if (s.getBalance() > 15000) {
                filteredBalance.add(s);
            }
        });

        printList(filteredBalance);

        System.out.println("=============================");
    }
}
