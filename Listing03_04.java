 /* This program displays the solution to the following exercise:
       
   
    Listing 3.4(ComputeAndInterpretBMI.java)
    "
        Write a program that prompts the user to enter a weight in pounds and height in inches
            and displays the BMI. Note that one pound is 0.45359237 kilograms, and one inch is
            0.0254 meters. CodeAnimation 3.4 gives the program.


      "

     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Listing03_04 {
  
    public static void main(String[] args) {
    // Create a Scanner
    Scanner input = new Scanner(System.in);

    // Prompt the user to enter weight in pounds
    System.out.print("Enter weight in pounds: ");  
    double weight = input.nextDouble();

    // Prompt the user to enter height in inches
    System.out.print("Enter height in inches: ");
    double height = input.nextDouble();

    final double KILOGRAMS_PER_POUND = 0.45359237; // Constant per textbook
    final double METERS_PER_INCH = 0.0254; // Constant per textbook

    // Compute BMI
    double weightInKilograms = weight * KILOGRAMS_PER_POUND;
    double heightInMeters = height * METERS_PER_INCH;
    double bmi = weightInKilograms / (heightInMeters * heightInMeters);

    // Display result
    System.out.println("BMI is " + bmi);
    if (bmi < 18.5)
      System.out.println("Underweight");
    else if (bmi < 25)
      System.out.println("Normal"); 
    else if (bmi < 30)
      System.out.println("Overweight");
    else
        System.out.println("Obese");
          

    
      //Close scanner (Not in textbook but good practice) - AED
        input.close();       
    
    }
}     