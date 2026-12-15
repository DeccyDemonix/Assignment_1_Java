/**
 * This program will turn Celsius into Fahrenheit
 * The Program will ask the user to give the system what is the temperature is in Celsius,
 * Then gives the answer back to the user
 * Made by: Declan Paul
 * Date: Sept 17, 2026
 */
package assign1;
import java.util.Scanner; // Putting a scanner into the code
public class Q2 {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in); // getting the scanner object
    System.out.print("Please enter a Celsius Temp:"); // Asks the user to put in a temperature that's in Celsius
    double dCelsius = input.nextDouble(); // User puts in the Temperature in Celsius
    int nFahrenheit = (int) (9.0/5.0 * dCelsius +32); // Takes the Celsius and puts it into the formula to calculate the Fahrenheit
    System.out.println("The Fahrenheit value for " +dCelsius+ " is " + nFahrenheit+ "F"); // Gives the user the answer in Fahrenheit
}}
