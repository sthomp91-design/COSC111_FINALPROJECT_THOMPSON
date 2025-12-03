import java.util.Scanner;
public class Finalproject {


public static void printMainMenu(){
        System.out.println("Welcome to the final project");
        System.out.println("1) Login ");
        System.out.println("2) Change User Info");
        System.out.println("3) Bank Acount");
        System.out.println("4) Shopping");
        System.out.println("5) Pokemon Starter Chooser");
        System.out.println("6) Logout");
    }
public static void printBankMenu(){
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
public static void printUserInfo(){
        System.out.println("User Info, enter number to change");
        System.out.println("1) Username");
        System.out.println("2) Password");
        System.out.println("3) Birthday");
        System.out.println("4) Status");
        System.out.println("5) Back to Main Menu");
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
Scanner kb = new Scanner(System.in);
printMainMenu();
int choice = kb.nextInt();
int nestMenu;
Boolean login;
 do { 
           if (choice == 1){
           System.out.println("Enter Username");
           String inputname = kb.next();
           System.out.println("Enter Password");
           String inputpassword = kb.next();
           if (  inputname  == inputpassword) {
           login = true;
           System.out.println("Succesfully logged in!");
           printMainMenu();
           choice = kb.nextInt();  

           }
           else 
           login = false;
           System.out.println("Login Failed");
           printMainMenu();
           choice = kb.nextInt();  

           }
           if (choice == 2){
            // set username and other userinfo 
            printUserInfo();
            System.out.println("Enter Number?");
            nestMenu= kb.nextInt();
           }    
           if (choice == 3){
           if(login = true){
            printBankMenu();
            System.out.println("Enter Number?");
            nestMenu= kb.nextInt();



            printMainMenu();
            choice = kb.nextInt();  
           }
           else{
            System.out.println("Not Logged in");
            printMainMenu();
            choice = kb.nextInt();  
           }

        }
           if (choice == 4){
            if(login = true){
            printBankMenu();
            System.out.println("Enter Number?");
            nestMenu= kb.nextInt();

           }
           else{
            System.out.println("Not Logged in");
            printMainMenu();
            choice = kb.nextInt();  
           }

            //online shopping function (locked behind password and username) draws from bank acount
           }
           if (choice == 5){
            if(login = true){
            

           }
           else{
            System.out.println("Not Logged in");
            printMainMenu();
            choice = kb.nextInt();  
           }
            
            
            // to be determined feature
           }        
    
        
        

    }while (choice != 6);
    System.out.println("Succesfully logged out");
    
}
}