/**
 * This program will turn Miles Per Gallon into Kilometers Per Litres
 * System will ask the user to provide the Miles Per Gallon,
 * Then will give back the answer to the user in Kilometers Per Gallon
 * Made By: Declan Paul
 * Date: Sept 17, 2026
 */
package assign1;
import java.util.Scanner; // Putting a scanner into the code
public class Q3 {
public static void main(String[] args){
    Scanner Userinput = new Scanner(System.in); // getting the scanner object
    System.out.print("Please enter MPG:"); // Asks user enter a value that's in Miles Per Gallon
    double dMPG =Userinput.nextDouble(); //  User puts in the Miles Per Gallon
    int nKilometers =(int) Math.round(0.425144* dMPG); // Takes the number from the Userinput and put it into the formula to calculate the Kilometers
    System.out.print("KM/L value is " + nKilometers); // Gives out the Kilometers value
}}
