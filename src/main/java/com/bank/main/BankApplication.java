package com.bank.main;
import java.util.Scanner;

import com.bank.operations.BalanceEnquiry;
import com.bank.operations.CreateAccount;
import com.bank.operations.Delete;
import com.bank.operations.Deposit;
import com.bank.operations.Transfer;
import com.bank.operations.Updates;
import com.bank.operations.Withdraw;



public class BankApplication{
   public static void main(String[] args) {
    
        while(true){
            Scanner sc = new Scanner(System.in);

            System.out.println("===========================================================");
            System.out.println("             🏦 WELCOME TO DIVAKAR BANK                     ");
            System.out.println("===========================================================");
            System.out.println("          Safe • Secure • Reliable Banking ");
            System.out.println("===========================================================");

            System.out.println("1.  Create New Account");
            System.out.println("2.  Deposit Money");
            System.out.println("3.  Withdraw Money");
            System.out.println("4.  Transfer Money");
            System.out.println("5.  Check Account Balance");
            System.out.println("6.  Update Account Details");
            System.out.println("7.  Delete Account");
            System.out.println("8.  Exit");
            System.out.println("===========================================================");
            System.out.print("Enter Your Choice :");

            int choice = sc.nextInt();
            sc.nextLine();

        
            switch (choice) {

                case 1: {
                    CreateAccount.createaccount(sc);
                    break;
                }

                case 2: {
                    Deposit.depositmoney(sc);
                    break;
                }
                case 3: {
                    Withdraw.withdrawmoney(sc); 
                    break;
                }
                case 4:{
                    Transfer.transfer(sc);
                    break;  
                }
                case 5: {
                    BalanceEnquiry.balanceEnquiry(sc);
                    break;
                }
                case 6: {
                    Updates.updates(sc);
                    break;

                }
                case 7: {
                    Delete.delete(sc);


                }
                case 8:{
                    System.out.println("\n==============================================");
                    System.out.println("🙏 Thank You for Banking with DIVAKAR BANK");
                    System.out.println("==============================================");
                    sc.close();
                    System.exit(0);
                    break;

                
                }
                default: {
                    System.out.println("❌ Invalid Choice");
                }
        
            }
        }
    
    }
}
