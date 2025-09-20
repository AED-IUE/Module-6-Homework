 /* This program displays the solution to the following exercise:
       
   
    Listing 3.2(SimpleIfDemo.java)
    "
        3.2 gives a program that prompts the user to enter an integer. If the
        number is a multiple of 5, the program displays HiFive. If the number 
        is divisible by 2, it displays HiEven.

      "

     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Listing03_02 {
  
    public static void main(String[] args) {
    // Create a Scanner
    Scanner input = new Scanner(System.in);

    System.out.print("Enter an integer: ");
    int number = input.nextInt();  

    //If Statements. Note that the book did not use braces {} for the if statements

    if (number % 5 == 0){
        System.out.println("HiFive");
    }

    if (number % 2 == 0){
        System.out.println("HiEven");
    }

    
      //Close scanner (Not in textbook but good practice)
        input.close();       
    
    }
}     