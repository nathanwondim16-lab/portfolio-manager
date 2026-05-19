package com.pluralsight.Models;

import com.pluralsight.interfaces.Valuable;

public class BankAccount implements Valuable {
    private final String name;
    private final int accountNumber;
    private double balance;


    public BankAccount(String name, int accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += Math.abs(amount);
    }

    public void withdraw(double amount) {
        if(balance > Math.abs(amount)) {
            balance -= Math.abs(amount);
        }
    }

    @Override
    public double getValue() {
        return balance;
    }
}
