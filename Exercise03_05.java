 /* This program displays the solution to the following exercise:
       
   
    Exercise 03.05 (Find future dates)
    "Write a program that prompts the user to enter an integer for today’s day of 
      the week (Sunday is 0, Monday is 1, . . . , and Saturday is 6). Also prompt
      the user to enter the number of days after today for a future day and
      display the future day of the week.
      
      "

     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Exercise03_05 {
  
    public static void main(String[] args) {
    // Create a Scanner
    Scanner input = new Scanner(System.in);

    // Prompt the user to enter today's day
    System.out.print("Enter today's day (0-6) with Sunday being 0: ");
    int today = input.nextInt();

    //Check for valid input
    if (today < 0 || today > 6) {
        System.out.println("Error: Invalid input. Please enter day again.");
        today = input.nextInt();

        if (today < 0 || today > 6) {
            System.out.println("Error: Invalid input. Exiting program.");
            System.exit(1); // Exit the program
        }
    }  

    // Prompt the user to enter the number of days after today
    System.out.print("Enter the number of days after today: ");
    int daysAfter = input.nextInt();

    // Check for valid input
    if (daysAfter < 0) {
        System.out.println("Error: Invalid input. Please enter a non-negative integer.");
        daysAfter = input.nextInt();

        if (daysAfter < 0) {
            System.out.println("Error: Invalid input. Exiting program.");
            System.exit(1); // Exit the program
        }
    }

    // Calculate future day
    int futureDay = (today + daysAfter) % 7;

    // Display results using if-else statements
    // Today's day display
    System.out.print("Today is ");
    if (today == 0) {
        System.out.print("Sunday");
    }
     else if (today == 1) {
        System.out.print("Monday");
    }
     else if (today == 2) {
        System.out.print("Tuesday");
    }
     else if (today == 3) {
        System.out.print("Wednesday");
    }
     else if (today == 4) {
        System.out.print("Thursday");
    }
     else if (today == 5) {
        System.out.print("Friday");
    }
     else {
        System.out.print("Saturday");
    }

    // Future day display
    System.out.print(" and the future day is ");
    if (futureDay == 0) {
        System.out.println("Sunday");
    }
     else if (futureDay == 1) {
        System.out.println("Monday");
    }
     else if (futureDay == 2) {
        System.out.println("Tuesday");
    }
     else if (futureDay == 3) {
        System.out.println("Wednesday");
    }
     else if (futureDay == 4) {
        System.out.println("Thursday");
    }
     else if (futureDay == 5) {
        System.out.println("Friday");
    }
     else {
        System.out.println("Saturday");
    }




    
     //Close scanner
     input.close();       
    
    }
}     