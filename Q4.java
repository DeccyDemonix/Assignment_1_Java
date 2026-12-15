/**
 * This program is just a Simple Calculator that will take two numbers and do the four main operations
 * The program will ask the user to provide two integers then ask why operation they want to use by typing in 1-4,
 * Then the program will give the answer back to the user.
 * Made by: Declan Paul
 * Date: Sept 17, 2026
 */
package assign1;
import java.util.Scanner; // Putting a scanner into the code
public class Q4 {
public static void main(String[] args) {
    Scanner Userinput = new Scanner(System.in); // getting the scanner object
    System.out.println("This program is just a simple calculator"); // Tells user that this is a Calculator
    System.out.print("Please input two integer operands: \n"); // Asks the user to put in two integers
    int nNumber1 = Userinput.nextInt(); // User puts in first integer
    int nNumber2 = Userinput.nextInt(); // User puts in second integer
    System.out.print("Please Indicate the type of operation you want to perform (1) Add, (2) Subtraction, (3) Multiplication, (4) Division \n"); // Asking what operation the user wants to use
    int nOperation = Userinput.nextInt(); // User will type in what operation they want
    int nResult; // This will be every codes name for the results
    if (nOperation == 1) { // if the user types in 1 this code will run
        nResult = nNumber1 + nNumber2; // Takes both integers and adds them together
        System.out.println("The result of this operation is " + nResult); // Gives the answer to the user
    }

else if(nOperation ==2){ // If the user types in 2 this code will run
       nResult = nNumber1 - nNumber2; // Takes both integers and subtracts them
       System.out.println("The result of this operation is " + nResult); // Gives the answer to the user

   }
   else if(nOperation ==3){ // If the user types in 3 this code will run
       nResult = nNumber1 * nNumber2; // Takes both integers and multiply them together
       System.out.println("The result of this operation is " + nResult); // Gives the answer to the user
   }
   else if(nOperation ==4){ // If user types in 4 this code will run
       nResult = nNumber1 / nNumber2; // Takes both integers and divide them together
       System.out.println("The result of this operation is " + nResult); // Gives the answer to the user
   }
   else{ // If user types a number over 4 this will run
       System.out.println("Invalid operation"); // Tells user that its invalid
   }
}}

