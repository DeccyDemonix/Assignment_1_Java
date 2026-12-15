/**
 * This program is to help with GST and PST taxes in items
 * The program will ask series of questions about the items then will calculate by what answers the user gives to the program,
 * The program will give the answer to the user either with only GST, PST, or both applied
 * Made by: Declan Paul
 * Date: Sept 19, 2026
 */
package assign1;

import java.util.Scanner; // Putting a scanner into the code
public class Q8 {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in); // Getting a Scanner put into this code

        System.out.println("This program will help you with your purchases"); // Tells the user what the program is fror
        System.out.println("Enter the value for all items:"); // System asks how much everything was
        double dTotal = userInput.nextDouble(); //  User types in how much all items were together
        System.out.println("Are you GST Exempt (y/Y)"); // System asking if GST is on the items
        String sGSTExempt = userInput.next().toUpperCase(); // User types in y or n, and if its in lowercase it will make it uppercase
        System.out.println("Is this purchase price for Kids Clothing (y/Y)"); // System asking if they're items are kids clothing
        String sKidsClothing = userInput.next().toUpperCase(); // User input y or n, and if its in lowercase it will make it uppercase

        double dGST = (1.05 * dTotal); // Calculates the total with the GST only
        double dPST = (1.06 * dTotal); // Calculates the total with the PST only
        double dBoth = Math.round(1.11 * dTotal);// Calculates the total but both GST and PST is applied also rounds the number to one decimal place

        if (sGSTExempt.equals("N") && sKidsClothing.equals("Y")) { // If the user types in n  and then y this code will run
            double dTax = (dGST); // Takes the answer from the dGST and puts it into dTax
            System.out.println("Final purchase price is " + dTax); // Gives the final price of the items

        } else if (sGSTExempt.equals("Y") && sKidsClothing.equals("N")) { // If the user types in y and then n this code runs
            double dTax = (dPST); // Takes the answer from the dPST and puts it into dTax
            System.out.println("Final purchase price is " + dTax); // Gives the final price of the items


        } else if (sGSTExempt.equals("N") && sKidsClothing.equals("N")) { // If the user types in two "n's" this code will run
            double dTax = (dBoth); // Takes the answer from dBoth and puts it into dTax
            System.out.println("Final purchase price is " + dTax); // Gives the final price of the items

        }
    }
}