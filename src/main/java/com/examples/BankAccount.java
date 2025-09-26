package com.examples;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {

    private List<Transaction> transactions = new ArrayList<Transaction>();

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void printTransactions() {
        double balance = 0;
        System.out.println("total transactions");
        for (Transaction t : transactions) {
            System.out.println(t.toString());
            balance += t.getAmount();
            System.out.println("Balance: " + balance);

        }
    }

    public double totalDeposit() {
        double depositAmount = 0;
        for (Transaction t : transactions) {
            if (t.getAmount() >= 0) {
                depositAmount+=t.getAmount();

            }
        }
        return depositAmount;
    }
    public double totalWithdrawals() {
        double withdrawalAmount = 0;
        for (Transaction t : transactions) {

            if (t.getAmount() < 0) {
                withdrawalAmount += t.getAmount();

            }

        }
        return withdrawalAmount;
    }
}