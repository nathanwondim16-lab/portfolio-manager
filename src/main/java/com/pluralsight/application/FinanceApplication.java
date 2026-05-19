package com.pluralsight.application;

import com.pluralsight.Models.BankAccount;
import com.pluralsight.interfaces.Valuable;

public class FinanceApplication {
    static void main(String[] args) {
        BankAccount account1 = new BankAccount("Pam", 123, 12500);
        Valuable account2 = new BankAccount("Gary", 456, 1500);

        account1.deposit(100);
        //account2.deposit(100); Doesn't work

        /*
        Questions:

        1. Did the deposit work for both accounts?
            * No because the reference type of the variable "account2" is Valuable
            and Valuable only has access to a getValue() method.

        2. What methods are available for account1?
            * Deposit(), Withdraw(), getBalance(), and getValue()

        3. What methods are available for account2?
            * getValue()
         */
    }
}
