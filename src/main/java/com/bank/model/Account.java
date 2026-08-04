package com.bank.model;



public class Account{
    private long accountNo;
    private String accountHolderName;
    private double balance;
    private int pin;

    public Account(long accountNo,String accountHolderName,double balance,int pin){
        this.accountNo = accountNo;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.pin = pin;
    }

    public long getAccountNo(){
        return accountNo;
    }
    public void  setAccountNo(long accountNo){
        this.accountNo = accountNo;
    }
    public String getAccountHolderName(){
        return accountHolderName;
    }
    public void  setAccountHolderName(String accountHolderName){
        this.accountHolderName = accountHolderName;
    }
    public double getBalance(){
        return balance;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }
    public int getPin(){
        return pin;
    }
   
    
    
    @Override
    public String toString(){
        return "Account{" +
            "accountNo=" + accountNo +
            ", accountHolderName='" + accountHolderName + '\'' +
            ", balance=" + balance +
            '}';
    }
   
}