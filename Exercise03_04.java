 /* This program displays the solution to the following exercise:
       
   
    Exercise 03.04 (Random month)
    "Write a program that randomly generates an integer between 1 and 12 and 
      displays the English month names January, February, . . . , December for
      the numbers 1, 2, . . . , 12, accordingly. 
      
    "

    int number = (int)(Math.random() * 12) + 1; //Since Math.random generates a 
      number between 0 and 1, we multiply by 12 to get a number between 0 and 12, 
      then add 1 to get a number between 1 and 12
    


     --Written by Adrian Daniel with some autofill on VS Code--
   */

   import java.util.Scanner;
   

   public class Exercise03_04 {
  
    public static void main(String[] args) {
    // Create a Scanner
    Scanner input = new Scanner(System.in);

    int number = (int)(Math.random() * 12) + 1; 
    
    
    //Determine month name. Extra spacing and brackets for personal readability

    if (number == 1){
      System.out.println("Month is Januaray");
    } 

    else if (number == 2){
      System.out.println("Month is February");
    }

    else if (number == 3){ 
      System.out.println("Month is March");
    }

    else if (number == 4){ 
      System.out.println("Month is April");
    }

    else if (number == 5) {
      System.out.println("Month is May");
    }

    else if (number == 6){ 
      System.out.println("Month is June");
     }
      
    else if (number == 7){ 
      System.out.println("Month is July");
     }

    else if (number == 8) {
      System.out.println("Month is August");
     }

    else if (number == 9){ 
      System.out.println("Month is September");
     }


    else if (number == 10){ 
      System.out.println("Month is October");
     }


    else if (number == 11){ 
      System.out.println("Month is November");
     }


    else {
      System.out.println("Month is December");
    }

  
    
     
    }
}     