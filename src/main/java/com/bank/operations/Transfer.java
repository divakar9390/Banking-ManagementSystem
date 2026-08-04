package com.bank.operations;
import java.util.InputMismatchException;
import java.util.Scanner;

import com.bank.model.Account;
import com.bank.service.AccountService;

public class Transfer {
    public static void transfer(Scanner sc){
        try {
                    System.out.println("\n--------------- MONEY TRANSFER REQUEST  ----------------");

                    System.out.print("Debit  Account Number  : ");
                    long accountNo1 = sc.nextLong();

                    System.out.print("Credit  Account Number  : ");
                    long accountNo2 = sc.nextLong();

                    System.out.print("Enter Amount  : ");
                    double amount = sc.nextDouble();

                    AccountService accountservice1 = new AccountService();
                    Account account1 = accountservice1.search(accountNo1);
                    Account account2 = accountservice1.search(accountNo2);
                   
                    System.out.print("Enter Pin : ");
                    int pin = sc.nextInt();
                    if(accountNo1 != accountNo2 ){
                        if(account1 != null){
                            if(account2 != null){
                                if(account1.getPin() == pin){
                                    if(account1.getBalance()>=amount){
                                        boolean  transfer =  accountservice1.transfer(accountNo1, accountNo2, amount);
                                        if(transfer){
                                            Account account3 = accountservice1.search(accountNo1);
                                            double balance = account3.getBalance();

                                            System.out.println("==============================================");

                                            System.out.println("✅ AMOUNT TRANSFERED SUCCESSFULLY");
                                            System.out.println("Available Balance : "+ balance );

                                        }else{
                                            System.out.println("==============================================");

                                            System.out.println("❌ AMOUNT TRANFER FAILED");

                                            System.out.println("==============================================");

                                        }

                                    }else{
                                        System.out.println("Transfer Request Declined ");
                                        System.out.println("Insufficient Balance");
                                    }
                                    
                                    

                                }else{
                                    System.out.println("Transfer Request Declined ");
                                    System.out.println("Unable to process your request Please Try again.");
                                    
                                }

                            }else{
                                System.out.println("Transfer Request Declined ");
                                System.out.println("Unable to process your request Please Try again.");
                            }
                        }else{
                            System.out.println("Transfer Request Declined");
                            System.out.println("Unable to process your request Please Try again.");
                        }
                    }else{
                        System.out.println("Transfer Request Declined");
                        System.out.println("Debit And Credit Account Number Should Not be same");
                    }
        } catch (InputMismatchException e) {
                    System.out.println("Invalid Input ! Please Enter valid Details ");
         }

    }
    
}
