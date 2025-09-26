package com.examples;

public class Transaction {

    private double amount;

    public Transaction(double amount) {
        this.amount = amount;
    }
    public double getAmount() {
        return amount;
    }


    public String toString() {
        if (amount >= 0) {
            return "Insättning: +" + amount + " kr";
        } else {
            return "Uttag: " + amount + " kr";
        }
    }
}
