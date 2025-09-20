 /* This program displays the solution to the following exercise:
       
   
    Exercise 03.10 (Game: addition quiz)

    "
    'Listing' 3.3, SubtractionQuiz.java, randomly generates a
      subtraction question. Revise the program to randomly generate an addition
      question with two integers less than 100.

     "

     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Exercise03_10 {
  
    public static void main(String[] args) {
    // Create a Scanner
    Scanner input = new Scanner(System.in);

     // Generate two random integers less than 100
    int number1 = (int)(Math.random() * 100);
    int number2 = (int)(Math.random() * 100);

    //  Prompt the student to answer "what is number1 + number2?"
    System.out.print("What is " + number1 + " + " + number2 + "? ");
    int answer = input.nextInt();
    
    //  Grade the answer and display the result
    if (number1 + number2 == answer)
        System.out.println("You are correct!");
    else {
        System.out.println("Your answer is wrong.");
        System.out.println(number1 + " + " + number2 + " should be " + (number1 + number2));   
    }

    
     //Close scanner 
     input.close();       
    
    }
}     