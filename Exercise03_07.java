 /* This program displays the solution to the following exercise:
       
   
    Exercise 03.07 (Financial application: monetary units)
    "Modify CodeAnimation 2.10, omputeChange.java, to display the nonzero denominations only,
       using singular words for single units such as 1 dollar and 1 penny, and plural words
       for more than one unit such as 2 dollars and 3 pennies.
        
    "

     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Exercise03_07 {
  
    public static void main(String[] args) {
    // Create a Scanner
    Scanner input = new Scanner(System.in);

    // Recieve the amount
        System.out.print("Enter an amount in double, for example 11.56: ");
        double amount = input.nextDouble();

        int remainingAmount = (int)(amount * 100);

      // Find the number of one dollars
        int numberOfOneDollars = remainingAmount / 100;
        remainingAmount = remainingAmount % 100;

        // Find the number of quarters in the remaining amount
        int numberOfQuarters = remainingAmount / 25;
        remainingAmount = remainingAmount % 25;

        // Find the number of dimes in the remaining amount
        int numberOfDimes = remainingAmount / 10;
        remainingAmount = remainingAmount % 10;

        // Find the number of nickels in the remaining amount
        int numberOfNickels = remainingAmount / 5;
        remainingAmount = remainingAmount % 5;

        // Find the number of pennies in the remaining amount
        int numberOfPennies = remainingAmount;

        // Display results
        System.out.println("Your amount " + amount + " consists of");
        
        //Dollars
        if (numberOfOneDollars == 1) {
            System.out.println("    " + numberOfOneDollars + " dollar");
        } 
        else if (numberOfOneDollars > 1) {
            System.out.println("    " + numberOfOneDollars + " dollars");
        }
        

        //Quarters
        if (numberOfQuarters == 1) {
            System.out.println("    " + numberOfQuarters + " quarter");
        } 
        else if (numberOfQuarters > 1) {
            System.out.println("    " + numberOfQuarters + " quarters");
        }
        

        //Dimes
        if (numberOfDimes == 1) {
            System.out.println("    " + numberOfDimes + " dime");
        } 
        else if (numberOfDimes > 1) {
            System.out.println("    " + numberOfDimes + " dimes");
        }
       

        //Nickels
        if (numberOfNickels == 1) {
            System.out.println("    " + numberOfNickels + " nickel");
        } 
        else if (numberOfNickels > 1) {
            System.out.println("    " + numberOfNickels + " nickels");
        }
       

        //Pennies
        if (numberOfPennies == 1) {
            System.out.println("    " + numberOfPennies + " penny");
        } 
        else if (numberOfPennies > 1) {
            System.out.println("    " + numberOfPennies + " pennies");
        }
        

    
     //Close scanner (Not in textbook but good practice) - AED
     input.close();       
    
    }
}     