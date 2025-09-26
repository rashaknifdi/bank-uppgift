package com.examples;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {


        Transaction t1 = new Transaction(1000);
        Transaction t2 = new Transaction(-200);
        Transaction t3 = new Transaction(-500);
        Transaction t4 = new Transaction(700);


        BankAccount bankAccount = new BankAccount();

        bankAccount.addTransaction(t1);
        bankAccount.addTransaction(t2);
        bankAccount.addTransaction(t3);
        bankAccount.addTransaction(t4);

        bankAccount.printTransactions();
        System.out.println("total withdrawals: " + bankAccount.totalWithdrawals());
        System.out.println("total deposit: " + bankAccount.totalDeposit());


    }
}
