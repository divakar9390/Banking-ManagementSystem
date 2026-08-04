package com.bank.updates;
import java.util.Scanner;

import com.bank.dao.AccountDAO;
import  com.bank.model.Account;
import com.bank.service.AccountService;

public class AccounUpdate {
    public static void accountnameupdate(){
        Scanner sc = new Scanner(System.in);
            System.out.println("\n===========================================================");
            System.out.println("             ✏️ UPDATE ACCOUNT HOLDER NAME");
            System.out.println("===========================================================");

            System.out.print("🏦 Account Number      : ");
            long accountNo = sc.nextLong();


            System.out.print("🔐 Enter PIN           : ");
            int pin = sc.nextInt();
            sc.nextLine(); // Consume newline

            System.out.println("-----------------------------------------------------------");

            

            System.out.print("📝 Enter New Name      : ");
            String newName = sc.nextLine();

            System.out.println("\nPlease wait............");
            AccountService a = new AccountService();
            Account account = a.search(accountNo);
            AccountDAO dao = new AccountDAO();

            

            if(account != null){
                if(account.getPin()==pin){
                   boolean namechange = dao.changeName(accountNo, newName);
                   if(namechange){
                    System.out.println("Name Updated Successfully");

                   }else{
                    System.out.println("Request failed ");
                   }


                }else{
                    System.out.println("Request Declined");
                }

            }else{
                System.out.println("Account Not Found");
            }
           

        
        


    }
    public static void pinupdate(){
        Scanner sc = new Scanner(System.in);
            System.out.println("\n===========================================================");
            System.out.println("             ✏️ UPDATE ACCOUNT HOLDER PIN");
            System.out.println("===========================================================");

            System.out.print("🏦 Account Number      : ");
            long accountNo = sc.nextLong();

            int newpin;
            while(true){
                System.out.print("📝 Enter New PIN      : ");
                newpin = sc.nextInt();
                if(newpin >= 1000 && newpin<=9999){
                      break;
                } else {
                            System.out.println("PIN must be exactly 4 digits. Please try again.");
                    }
            }

            System.out.print("🔐 Enter PIN           : ");
            int pin = sc.nextInt();
            sc.nextLine(); 

            System.out.println("-----------------------------------------------------------");

            AccountService a = new AccountService();
            Account account = a.search(accountNo);
            AccountDAO dao = new AccountDAO();
            
            

            

            System.out.println("\nPlease wait............");

            if(account != null){
                if(account.getPin()==pin){
                   boolean pinchange = dao.changePin(accountNo, newpin);
                   if(pinchange){
                    System.out.println("PIN Updated Successfully");

                   }else{
                    System.out.println("Request failed ");
                   }


                }else{
                    System.out.println("Request Declined");
                }

            }else{
                System.out.println("Account Not Found");
            }
           

        
        


    }
}
