package com.bank.operations;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

import com.bank.model.Account;
import com.bank.service.AccountService;

public class CreateAccount {
    public static void createaccount(Scanner sc){
        System.out.println("--------------- CREATE ACCOUNT ----------------");
        try {
            Random random = new Random();

                long accountNo ;

                System.out.print("👤 Account Holder Name : ");
                String name = sc.nextLine();

                System.out.print("💰 Initial Balance : ");
                double balance = sc.nextDouble();
                int  pin ;
                while (true) {

                    System.out.print("Set 4-digit PIN: ");

                    pin = sc.nextInt();

                    if (pin >= 1000 && pin <= 9999) {
                        break;  
                    } else {
                        System.out.println("PIN must be exactly 4 digits. Please try again.");
                    }
                }
                System.out.println("Please wait............");

                

                AccountService accountService = new AccountService();
                do {
                    accountNo = 1000000000000L +(long)(Math.random() * 9000000000000L);
                } while (accountService.search(accountNo) != null);
                Account account = new Account(accountNo, name, balance,pin);

                Account account2 = accountService.search(accountNo);

                if(account2 == null){
                    boolean created = accountService.create(account);

                    if (created) {
                        System.out.println("==============================================");
                        System.out.println("✅ ACCOUNT CREATED SUCCESSFULLY");
                        System.out.println("Your Account Number:" +accountNo);
                        System.out.println("==============================================");
                    } else {
                        System.out.println("==============================================");
                        System.out.println("❌ ACCOUNT CREATION FAILED");
                        System.out.println("==============================================");
                    }
                
                }else{
                    System.out.println("Account already exists");
                }
            
        } catch (InputMismatchException e) {
            System.out.println("Invalid Inputs ! Please Enter Valid Details ");
        }
                
                

    }
    
}
