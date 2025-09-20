 /* This program displays the solution to the following exercise:
       
   
    Exercise 03.01 (Algebra: solve quadratic equations)
    "The two roots of a quadratic equation ax2 + bx + c = 0 can be obtained using 
      the following formula:
      r_1 = (−b + Math.pow(b*b − 4ac, 0.5)/2a and r_2 = (−b - Math.pow(b*b − 4ac, 0.5)/2a

    b^2 − 4ac is called the discriminant of the quadratic equation. If it is positive, the
      equation has two real roots. If it is zero, the equation has one root. If it is
      negative, the equation has no real roots.

    Write a program that prompts the user to enter values for a, b, and c and displays the
      result based on the discriminant. If the discriminant is positive, display two roots.
      If the discriminant is 0, display one root. Otherwise, display:
        "The equation has no real roots.”

    Note you can use Math.pow(x, 0.5) to compute sqrt(x).
    
    
    "

     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Exercise03_01 {
  
    public static void main(String[] args) {
    // Create a Scanner
    Scanner input = new Scanner(System.in);

    // Prompt the user to enter values for a, b, and c
    System.out.print("Enter values for a, b, and c, note a cannot be 0: ");
    double a = input.nextDouble();
    double b = input.nextDouble();
    double c = input.nextDouble();

    // Check if a is 0
    if (a == 0) {
      System.out.println("The value of a cannot be 0.");

      //ask for new value of a
      System.out.print("Please enter a non-zero value for a: ");
      a = input.nextDouble();

      // Check a agin, if a is still 0, exit the program
      if (a == 0) {
        System.out.println("The value of a cannot be 0. Exiting program.");
        System.exit(1); // Exit the program
      }
    }

    // Calculate the discriminant to determine the number of roots and for the root calculations
    double discriminant = b * b - 4 * a * c;

    // Determine the number of roots based on the discriminant
    if (discriminant > 0) {
      // Two real roots
      double root1 = (-b + Math.pow(discriminant, 0.5)) / (2 * a);
      double root2 = (-b - Math.pow(discriminant, 0.5)) / (2 * a);
      System.out.println("The equation has two real roots: " + root1 + " and " + root2);
    }
    else if (discriminant == 0) {
      // One real root
      double root = -b / (2 * a);
      System.out.println("The equation has one real root: " + root);
    }
    else {
      // No real roots 
      System.out.println("The equation has no real roots.");
    }
    

    
     //Close scanner
     input.close();       
    
    }
}     