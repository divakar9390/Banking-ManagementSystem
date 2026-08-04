package com.bank.operations;
import java.util.Scanner;

import com.bank.dao.AccountDAO;
import com.bank.model.Account;
import com.bank.service.AccountService;
public class Delete {

    public static void delete(Scanner sc){

        System.out.println("\n===========================================================");
        System.out.println("                🗑 DELETE ACCOUNT");
        System.out.println("----------------------------------------------");
        System.out.println("===========================================================");
        System.out.println("        Permanently Delete Your Bank Account");
        System.out.println("===========================================================\n");

        System.out.print("🏦 Account Number : ");
        long accountNo = sc.nextLong();

        System.out.print("🔐 Enter PIN      : ");
        int pin = sc.nextInt();
        sc.nextLine();
        AccountService a = new AccountService();
        AccountDAO dao = new AccountDAO();

        Account account = a.search(accountNo);

        System.out.println("Are you sure you want to continue?");
        System.out.println("1.yes");
        System.out.println("2.No");


        int choice  = sc.nextInt();

        switch(choice){

            case 1: {
                        if(account != null){
                    if(account.getPin()==pin){
                        boolean delete = dao.deleteAccount(accountNo);
                        if(delete){
                            System.out.println("==============================================");

                            System.out.println("✅ Account Deleted SUCCESSFULLY");
                            System.out.println("Account No: " + account.getAccountNo());
                            System.out.println("Account Holder Name: " + account.getAccountHolderName());

                            System.out.println("==============================================");

                           


                        }else{
                            System.out.println("==============================================");

                            System.out.println("❌ Account Delete Request FAILED");

                            System.out.println("==============================================");

                        }

                        
                    }else{
                        System.out.println("Delete Request Declined ");
                        System.out.println("Unable to process your request Please Try again.");
                    }

                   }else{
                            System.out.println("REQUEST DECLINED");
                            System.out.println("Unable to process your request Please Try again.");
                    }
                    break;

                }

                case 2 : {
                    System.out.println("Back to Main menu");
                }
                break;
        }
        
        


    }
    
}
