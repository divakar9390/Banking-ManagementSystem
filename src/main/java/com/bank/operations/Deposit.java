package com.bank.operations;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.bank.model.Account;
import com.bank.service.AccountService;

public class Deposit {
    public static void depositmoney(Scanner sc){
        System.out.println("\n--------------- DEPOSIT MONEY ----------------");

                try {
                        System.out.print("🏦 Account Number : ");
                        long accountNo = sc.nextLong();

                        System.out.print("💰 Deposit Amount : ");
                        double amount = sc.nextDouble();

                        System.out.println("Please wait............");


                        AccountService accountService = new AccountService();
                        Account account = accountService.search(accountNo);
                        
                        if(account != null){
                            boolean deposit = accountService.deposit(accountNo, amount);
                            



                            if (deposit) {
                                Account account2 = accountService.search(accountNo);
                                double balance = account2.getBalance();

                                System.out.println("==============================================");

                                System.out.println("✅ AMOUNT DEPOSITED SUCCESSFULLY");
                                System.out.println("Available Balance : "+ balance );


                                System.out.println("==============================================");

                            } else {

                                System.out.println("==============================================");

                                System.out.println("❌ AMOUNT DEPOSIT FAILED");

                                System.out.println("==============================================");

                            }

                        }else{
                            System.out.println("Delete Request Declined ");
                            System.out.println("Unable to process your request Please Try again.");
                        }
                    
                } catch (InputMismatchException e) {
                    System.out.println(" Invalid Input ! Please Enter Valid Details  ");
                }
    }
}
