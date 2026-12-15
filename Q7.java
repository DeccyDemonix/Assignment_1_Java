/**
 * This program will convert Canadian money into the four currency the program is offering to convert
 * The program will ask the user to give the Canadian amount then ask what currency they want to convert into,
 * Then after the program will give the answer to the user for what currency that wanted it in.
 * Made by: Declan Paul
 * Date: Sept 17, 2026
 */
package assign1;
import java.util.Scanner; // Putting a scanner into the code
public class Q7 {
public static void main(String[] args) {
    Scanner Userinput = new Scanner(System.in); // getting the scanner object
    System.out.println("This program will help with conversion to different currency"); // Tells the user what this program does
    System.out.print("How many Canadian Dollars would you like to convert:"); // Tells the user to how much Canadian dollars they would like to convert
    double dCanadianmoney = Userinput.nextDouble(); // User inputs the Canadian money
    System.out.print("Do you wish to convert to Pounds(1), Euros(2), USD(3), or Pesos(4) \n"); // Gives the user different options to choose from moves to next line to type in there answer
    double dOperation = Userinput.nextDouble(); // User will input what conversion they want
    double dresult; // This will help each code to have the same name for the conversion
    if (dOperation == 1) { // If user types in 1 this code will happen
        dresult = (double) Math.round(0.54 * dCanadianmoney * 100) /100; // Whatever the Canadian amount the user types in will get multiplied by the exchange rate for Pounds and also rounds to two decimal places
        String sType= ("POUNDS");// This is what currency is in and stores the name for the next line of code
        System.out.printf("That is %.2f %s",dresult, sType ); // System gives the answer to the user, and rounds it to two decimal places
    }

    else if(dOperation ==2){ // If user types in 2 this code will happen
        dresult = (double) (0.64 * dCanadianmoney * 100) /100; // Whatever the Canadian amount the user types in will get multiplied by the exchange rate for Euros also rounds to two decimal places
        String sType= ("EUROS"); // This is what currency it is in and stores the name for the next line of code
        System.out.printf("That is %.2f %s",dresult, sType); // System gives the answer to the user, and rounds it to two decimal places

    }
    else if(dOperation ==3){ // If user types in 3 this code will happen
        dresult = (double) Math.round(0.74 * dCanadianmoney * 100) / 100; // Whatever the Canadian amount the user types in will get multiplied by the exchange rate of USD also rounds to two decimal places
        String sType= ("USD");// This is what currency is in and stores the name for the next line of code
        System.out.printf("That is %.2f %s",dresult, sType); // System gives the answer to the user, and rounds it to two decimal places
    }
    else if(dOperation ==4){ // If user types in 4 this code will happen
        dresult = (double) Math.round(13.93 * dCanadianmoney * 100.0) / 100.0; // Whatever the Canadian amount the user types in will get multiplied by the exchange rate of Peso also rounds to two decimal places
        String sType= ("PESOS");// This is what currency is in and stores the name for the next line of code
        System.out.printf("That is %.2f %s", dresult, sType); // System gives the answer to the user, and rounds it to two decimal places
    }
    else{//If user doesn't type the correct number for operations this code will run
        System.out.println("Invalid operation"); // If users enters under 1 or over 4 this error will occur
    }
}}

