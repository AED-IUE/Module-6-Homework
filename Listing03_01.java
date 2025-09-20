 /* This program displays the solution to the following exercise:
       
   
    Listing 3.1(AdditionQuiz.java)
    "
    Suppose you want to develop a program to let a first-grader practice addition. The
      program randomly generates two single-digit integers, number1 and number2, and
      displays to the student a question such as “What is 1 + 7?,” as shown in the sample run in
      CodeAnimation 3.1. After the student types the answer, the program displays a message to
      indicate whether it is true or false.

      There are several ways to generate random numbers. For now, generate the first integer
        using System.currentTimeMillis() % 10 (i.e., the last digit in the current time) and
        the second using System.currentTimeMillis() / 10 % 10 (i.e., the second last
        digit in the current time). CodeAnimation 3.1 gives the program. Lines 5–6 generate two
        numbers, number1 and number2. Line 14 obtains an answer from the user. The answer is
        graded in line 18 using a Boolean expression number1 + number2 == answer.
      "

     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Listing03_01 {
  
    public static void main(String[] args) {
        // Create a Scanner
      Scanner input = new Scanner(System.in);

     //Generate our random numbers using given suggestions
      int number1 = (int)(System.currentTimeMillis() % 10);
      int number2 = (int)(System.currentTimeMillis() / 10 % 10);

      System.out.print("What is " + number1 + " + " + number2 + "? ");
      
      int answer = input.nextInt();

      //Check answer

      System.out.println(number1 + " + " + number2 + " = " + answer + " is " + (number1 + number2 == answer));



      //Close scanner (Not in textbook but good practice)
        input.close();       
    
    }
}     