package com.bankSystem;

public class Account {
    private int accountNumber;
    private String accountHolder;
    private double balance;

    public Account(int accountNumber,String accountHolder,double balance){
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    //getters and setters
    public int getAccountNumber(){
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void deposit(double amount){
        balance= balance + amount;
    }

    public boolean withdraw(double amount){
        if(balance >= amount){
            balance = balance - amount;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString(){
        return "Account Numberr : " + accountNumber + " , Holder : " + accountHolder +
                " , Balance : " + balance;
    }
}
