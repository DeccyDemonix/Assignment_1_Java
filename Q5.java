/**
 * This program will turn Pounds into Kilograms
 * This program will ask the user to give how much pounds something is,
 * Then gives back the answer in Kilograms
 * Made by: Declan Paul
 * Date: Sept 17. 2026
 */
package assign1;
import java.util.Scanner; // Putting a scanner into the code
public class Q5 {
public static void main(String[] args){
    System.out.println("Enter a number in pounds:"); // Tells user to enter a number that is in pounds

    Scanner Userinput = new Scanner(System.in); // getting the scanner object

    double dPounds =Userinput.nextDouble(); //User types in the pounds

    double dRound = Math.round(0.454 * dPounds * 10) / 10.0; //It will take the number from what the user typed in and puts it into a formula, and it will round the number to one decimal place

    System.out.println(dPounds + " pounds is " +dRound+ " kg"); // Gives the user the Kilogram amount

}}
