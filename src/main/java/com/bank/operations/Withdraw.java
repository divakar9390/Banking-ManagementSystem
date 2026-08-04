package com.bank.operations;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.bank.model.Account;
import com.bank.service.AccountService;

public class Withdraw {
    public static void withdrawmoney(Scanner sc){
        System.out.println("\n--------------- WITHDRAW MONEY ----------------");

                try {
                        System.out.print("🏦 Account Number : ");
                        long accountNo = sc.nextLong();

                        System.out.print("💰 Withdraw Amount : ");
                        double amount = sc.nextDouble();
                        
                        
                        System.out.print("Enter PIN:");
                        int  pin = sc.nextInt();



                        System.out.println("Please wait............");


                        AccountService accountService = new AccountService();
                        Account account = accountService.search(accountNo);
                        
                        if(account != null){
                            if(pin==account.getPin()){
                                if(account.getBalance()>= amount){
                                        boolean Withdraw = accountService.withdraw(accountNo, amount);
                                    



                                    if (Withdraw) {
                                        Account account2 = accountService.search(accountNo);
                                        double balance = account2.getBalance();

                                        System.out.println("==============================================");

                                        System.out.println("✅ AMOUNT WITHDEAW SUCCESSFULLY");
                                        System.out.println("Available Balance : "+ balance );


                                        System.out.println("==============================================");

                                    } else {

                                        System.out.println("==============================================");

                                        System.out.println("❌ AMOUNT WITHDRAW FAILED");

                                        System.out.println("==============================================");

                                    }

                                }else{
                                    System.out.println("Insufficient Balance");
                                }
                            }else{
                                System.out.println("Withdraw Declined");
                            }
                            

                        }else{
                            System.out.println("Account Not Found");
                        }
                    
                } catch (InputMismatchException e) {
                    System.err.println("Oops Invalid Input! ");
                }
    }
    
}
