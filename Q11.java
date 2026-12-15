/**
 * This program will check and see how much the shipping will be by the weight of the package
 * The program will ask the employee to give how heavy is the package, but anything under 0.1 and over 20.0 won't be shipped
 * Then the program will give the answer back to the user for how much shipping will cost
 * Made By: Declan Paul
 * Date: Sept 18, 2026
 */
package assign1;
import java.util.Scanner; // Putting a scanner into the code
public class Q11 {
    public static void main(String[] args) {
        Scanner Userinput = new Scanner(System.in); // getting the scanner object
        System.out.print("Please enter the Weight of the package to be shipped: "); // Telling the user to put in the Weight of the package
        float fWeight = Userinput.nextFloat(); // This would be the number the user puts in
        if (fWeight > 0.1 && 1.0 >= fWeight) { // if the user put in a number between 0.1 and 1.0 or is equal to 1.0 this code will run
            double dShipping = 7.50; //  Gives the value for the shipping
            System.out.printf("The shipping cost is %.2f " ,dShipping); // Tells the user how much the shipping will cost
        } else if (fWeight > 1.1 && 3.0 >= fWeight) { //if the user put in a number between 1.1 and 3.0 or is equal to 3.0 this code will run
            double dShipping = 12.50; // Gives the value for the shipping
            System.out.printf("The shipping cost is %.2f ",dShipping); // Tells the user how much the shipping will cost
        } else if (fWeight > 3.1 && 10.0 >= fWeight) { // if the user put in a number between 3.1 and 10.0 or is equal to 10.0 this code will run
            double dShipping = 22.50; // Gives the value for the shipping
            System.out.printf("The shipping cost is %.2f" ,dShipping); // Tells the user how much the shipping will cost
        } else if (fWeight > 10.1 && 20.0 >= fWeight) { // if the user put in a number between 10.1 and 20.0 or is equal to 20.0 this code will run
            double dShipping = 31.00; // Gives the value for the shipping
            System.out.printf("The shipping cost is %.2f" ,dShipping); // Tells the user how much the shipping will cost
        } else { // If user puts a number over 20.0 or under 0.1 this code will run
            System.out.println("Cannot be shipped;  weight is invalid"); // Tells the user that the package cannot ship
        }
    }
}
