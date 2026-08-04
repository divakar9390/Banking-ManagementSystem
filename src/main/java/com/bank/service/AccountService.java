package com.bank.service;


import com.bank.dao.AccountDAO;
import com.bank.model.Account;



public class  AccountService{
    public boolean create(Account account){
        AccountDAO dao = new AccountDAO();
        return dao.createAccount(account);

    }
    public boolean deposit(long accountNo,double balance ){
       
       
       AccountDAO accountdao = new AccountDAO();
       return  accountdao.deposit(accountNo,balance);


    }
    public Account search(long AccountNo){
        AccountDAO accountdao = new AccountDAO();
        return  accountdao.search(AccountNo);

    }
    public boolean withdraw(long AccountNo,double Amount){
        AccountDAO dao = new AccountDAO();
        return dao.withdraw(AccountNo, Amount);
    }
    public boolean transfer(long AccountNo1,long AccountNo2,double Amount){
        AccountDAO dao = new AccountDAO();
        return dao.transfer(AccountNo1, AccountNo2, Amount);
    }
    
}