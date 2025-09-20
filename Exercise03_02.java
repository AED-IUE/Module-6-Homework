 /* This program displays the solution to the following exercise:
       
   
    Exercise 03.02 (Game: add three numbers)
    "The program in "Listing03_01" , AdditionQuiz.java, generates two integers and prompts
         the user to enter the sum of these two integers. Revise the program to generate
         three single-digit integers and prompt the user to enter the sum of these three
         integers.
  
     "

     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Exercise03_02 {
  
    public static void main(String[] args) {
    // Create a Scanner
    Scanner input = new Scanner(System.in);

     //Generate our random numbers using given suggestions
      int number1 = (int)(System.currentTimeMillis() % 10);
      int number2 = (int)(System.currentTimeMillis() / 10 % 10);
      int number3 = (int)(System.currentTimeMillis() / 100 % 10);

      System.out.print("What is " + number1 + " + " + number2 + " + " + number3 + "? ");
      
      int answer = input.nextInt();

      //Check answer

      System.out.println(number1 + " + " + number2 + " + " + number3 + " = " + answer + " is " + (number1 + number2 + number3 == answer));


    
     //Close scanner
     input.close();       
    
    }
}     