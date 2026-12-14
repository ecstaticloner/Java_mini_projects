import java.util.Scanner;
public class Calculator{
  public static void main(String[] args){
    
    System.out.println("  ");
    System.out.println("=====================================");
    System.out.println("==========Java Calculator============");
    System.out.println("==========***************============");
    System.out.println("    ");
    System.out.println("    ");
    
    Scanner input = new Scanner(System.in); // Scanner object creation.
    
    // Scanner input 
    
    System.out.println("Enter the first number");
    int number1 = input.nextInt();
    System.out.println("Enter the second number");
    int number2 = input.nextInt();
    
    input.nextLine();
    
    System.out.println("Enter the operator , + , - ,  *,  / ");  
    String operator = input.nextLine();
    
    switch(operator){
    case "+" : 
    System.out.println(number1 + number2);
    break;
    
    case "-":
    int difference;
    difference = Math.abs(number1-number2);
    System.out.println(difference);
    break;
    
    case "*" :
    int product;
    product = number1 * number2;
    System.out.println(product);
    break;
    
    case "/" :
    double quotient;
    if(number2 != 0){
    quotient = number1 / number2;
    System.out.println(quotient);
    }
    else{
    System.out.println("Not Defined");
    break;
    }
    
    }
    input.close();
    
   } 
    
}    
    
    
    
