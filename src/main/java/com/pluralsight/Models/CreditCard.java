package com.pluralsight.Models;

import com.pluralsight.interfaces.Valuable;

public class CreditCard implements Valuable {
    private final String name;
    private final String accountNumber;
    private double balance;


    public CreditCard(String name, String accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void charge(double amount) {
        balance -= Math.abs(amount);
    }

    public void pay(double amount) {
        balance += Math.abs(amount);
    }

    @Override
    public double getValue() {
        return balance;
    }
}
