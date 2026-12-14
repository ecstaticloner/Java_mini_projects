import java.util.Scanner;
import java.lang.*;

public class ATM{
  public static void main(String[] args){
    
    // Scanner class created.
    Scanner input = new Scanner(System.in);
    
    int balance = 1000000;
    
    int correctPin = 1234;
    System.out.println(" Enter your pin");
    int pin = input.nextInt();
    
    if(pin == correctPin){
      System.out.println("******************************************");
      System.out.println("----------- Welcome to  the ATM.---------- ");
      System.out.println("*******************************************");
      System.out.println("Choose the menu.");
      System.out.println("1 : Check account balance.");
      System.out.println("2 : Deposit cash.");
      System.out.println("3 : Withdraw cash.");
      System.out.println("4 : Exit.");
      }
     else{
     System.out.println("Sorry incorrect pin, try again.");
     System.exit(0);
     }

    int menu = input.nextInt();
    
     //Menu display.
     switch(menu){
     
      case 1: 
      System.out.println("Your account balance is" +balance+" Euros.");
      break;
      
      case 2:
        System.out.println("Enter the amount you want to deposit");
        int amount = input.nextInt();
        System.out.println("put the money in the slot");
        System.out.println("Money deposited successfully");
        balance += amount;
        System.out.println("Current balance is"+ balance);     
        break;
     
     case 3:
        System.out.println("Enter the amount");
        amount = input.nextInt();
        balance -= amount;
        System.out.println("Your current account balance is "+ balance+"Euros.");
        break;
        
    case 4:
      input.close();
      break;
      
    default:
      System.out.println("Invalid choice.");
      break;
      
     }
      
      
      
 }
} 
 
 
    
    
    
