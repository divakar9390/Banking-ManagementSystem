package com.bank.operations;

import java.util.Scanner;

import com.bank.updates.AccounUpdate;

public class Updates {
    public static void updates(Scanner sc){
        try {
            System.out.println("\n===========================================================");
                System.out.println("              ✏️ UPDATE ACCOUNT DETAILS");
                System.out.println("===========================================================");
                System.out.println("          Update Your Account Information Securely");
                System.out.println("===========================================================\n");


                System.out.println("\n-----------------------------------------------------------");
                System.out.println("📝 Update Options");
                System.out.println("-----------------------------------------------------------");
                System.out.println("1. 👤 Update Account Holder Name");
                System.out.println("2. 🔐 Change PIN");
                System.out.println("3. ↩ Back to Main Menu");
                System.out.print("\nEnter Your Choice : ");

                int updateChoice = sc.nextInt();
                sc.nextLine(); // Consume newline

                switch (updateChoice) {

                    case 1:
                         
                        AccounUpdate.accountnameupdate();
                        break;

                    case 2:
                        AccounUpdate.pinupdate();

                    case 3:
                        System.out.println("Returning to Main Menu...");
                        break;

                    default:
                        System.out.println("❌ Invalid Choice");
                }
            
        } catch (Exception e) {
        }
    }
    
}
