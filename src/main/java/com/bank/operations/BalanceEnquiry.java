package com.bank.operations;
import java.util.InputMismatchException;
import java.util.Scanner;

import com.bank.model.Account;
import com.bank.service.AccountService;
public class BalanceEnquiry {
    public static void balanceEnquiry(Scanner sc){
        
        try {
                    System.out.println("\n--------------- BALANCE ENQUIERY ----------------");

                    System.out.print("🏦 Account Number : ");
                    long accountNo = sc.nextLong();

                     System.out.print("Enter Pin : ");
                     int pin = sc.nextInt();

                    System.out.println("Please wait................ "); 

                    AccountService accountService = new AccountService();
                    Account account = accountService.search(accountNo);
                    if(account.getPin()== pin){
                        if(account != null){
                            System.out.println("Available Balance:" +account.getBalance());
                        }
                        else{
                            System.out.println("REQUEST DECLINED");
                            System.out.println("Unable to process your request.");
                            
                        }
                    }else{
                        System.out.println("REQUEST DECLINED");
                        System.out.println("Unable to process your request.");
                    }
                    
                } catch (InputMismatchException e) {
                    System.err.println("Invalid Input! Please enter a valid Account Number.");
                    sc.nextLine();
                }

    }
    
}
