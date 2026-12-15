/**
 * This program will see if a number is can be divided by 5,6 or both
 * The program will ask the user to type in a number then will go through series of checks to see if it can be divided,
 * Then the program will give the answer back to the user if the number can be divided by the numbers or not
 * Made By: Declan Paul
 * Date: Sept 18, 2026
 */
package assign1;
import java.util.Scanner; // Putting a scanner into the code
public class Q9 {
    public static void main(String[] args) {
        Scanner Userinput = new Scanner(System.in); // getting the scanner object
        System.out.println("Please enter a number:"); // Asks user to enter a number
        int nNumber = Userinput.nextInt();// User types in a number
        if (nNumber % 5 == 0 && nNumber % 6 == 0) { // Checking if the number can be divided by both
        } else if (nNumber % 5 == 0) { // Checking if the number can be divided by 5

        } else if (nNumber % 6 == 0) { // Checking if the number can be divided by 6

        }
        boolean divisibleBoth = (nNumber % 5 == 0) && (nNumber % 6 == 0); // See if the number the user input can be or can't be divided by 5 and 6, if false ot true it will continue
        boolean divisible5 = (nNumber % 5 == 0); // see if the number the user inputs is only can be divided by 5, if false or true the code will keep on going
        boolean divisible6 = (nNumber % 6 == 0); // see if the number user inputs is only can be divided by 6, if false or true the code will keep on going.

        if (divisibleBoth) { //If the first boolean is true it will block the other else if codes from running
            System.out.println("The number is divisible by both 5 and 6");// System will give the answer to the user
        } else if (divisible5) { //If the second boolean is true it will block the other else if codes from running
            System.out.println("The number is divisible by 5"); // System will give the answer to the user
        } else if (divisible6) {// If the third boolean is true it will block the other else if codes from running
            System.out.println("The number is divisible by 6"); // System will give the answer to the user
        } else { // If none of the booleans is true this code will run
            System.out.println("The number is not divisible by 5 or 6"); // System tells user the number cannot be divided by both numbers
        }
    }
}



