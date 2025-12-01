import java.util.Scanner;
public class Finalproject {

class UserInfo {
    String name;   
    String password;       
    String[] loginInfo = { name, password };
    String birthday;
    String status;
    Double bankfunds;
}
public static void printMainMenu(){
        System.out.println("Welcome to the final project");
        System.out.println("1) Login ");
        System.out.println("2) Change User Info");
        System.out.println("3) Bank Acount");
        System.out.println("4) Shopping");
        System.out.println("5) To be determined");
        System.out.println("6) Logout");
    }
public static void printbankMenu(){
        System.out.println("Welcome to COSC ATM");
        System.out.println("1) Deposit");
        System.out.println("2) Withdraw");
        System.out.println("3) Check Balance");
        System.out.println("4) Exit");
    }
static double withdraw(double balanceCents, double amountCents){
        double updatedBalance = balanceCents;
         if (balanceCents >= amountCents){
            updatedBalance -= amountCents;
        }else{
            System.out.println("Insufficient funds. Balance remains: $" + (balanceCents/100));
        }

        
        return updatedBalance;
    }
public static String formatCents(double cents){
        String formatted = "";
        double amount = 0.0;
        // calculate dollar amount of cents provided (i.e. cents = 1205 -> 12.05)
        if (cents>100) {
            amount = cents/100.00;

        }

        // build formatted String to include the dollar representation of the cents given (i.e. $12.05)
        formatted +=  amount;
        return formatted;
    }

public static double deposit(double balanceCents, double amountCents){
        double updatedBalance = balanceCents;
        // Ensure that it is a positive value

        
        if (amountCents > 0){
            updatedBalance += amountCents;
        }else{
            System.out.println("Enter the amount in a positive value");
        }

        // else, let the user know the amount must be greater than 0.
        
        return updatedBalance;
    }

public static void main(String[] args){
System.out.println("Welcome to the final project");


 do { 
           printMenu(); 
           choice = readMenuChoice(kb);
           if (choice == 1){
            //login with username and password
           }
           if (choice == 2){
            // set username and other userinfo 
           }    
           if (choice == 3){
            //banking function (locked behind password and username)
           
        }
           if (choice == 4){
            //online shopping function (locked behind password and username) draws from bank acount
           }
           if (choice == 5){
            // to be determined feature
           }        
         while (choice != 6);
        //log out and exit program

    }

}
}