/**
 * This program will check if a number between 100 and 999 is an palindrome
 * The program will ask the user to give an number, then will go though series of formulas to check if the number is an palindrome or not,
 * Then the program will give the answer back to the user
 * Made By: Declan Paul
 * Date: Sept 18, 2026
 */
package assign1;
import java.util.Scanner; // Putting a scanner into the code
public class Q10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // getting the scanner object

        System.out.println("This program will check if a number between 100 and 999 is a palindrome "); // Tells the user what this program is about
        System.out.println("Please enter a number between 100 and 999:"); // Asks user to enter a number between 100 and 999
        int nPalindrome = input.nextInt(); // User inputs a number
        int nNumber = nPalindrome % 10; // it will find the remainder of the number the user input
        int nRemainder = nPalindrome / 10; // Then will divide the number to get a decimal place, int can't hold decimals so it becomes a full number

        int nNumber2 = nRemainder % 10; // Takes the iRemainder and finds the remainder of that number
        int nRemainder2 = nRemainder / 10; // Divides the iRemaining and divides it to get a decimal, int can't hold decimals so it becomes a full number
        int nRemainder3 = nRemainder2 % 10; // After there will only be one digit left and that will be the remainder
        int nSum = nNumber - nRemainder3; // It will take the first remainder and subtract the third remainder

        if (nSum == 0) { // if its 0 then it will be a palindrome
            System.out.println("The number " + nPalindrome + " is a palindrome"); // Tells user it's a palindrome
        } else { // if it doesn't equal 0 then its not a palindrome
            System.out.println("The number " + nPalindrome + " is not a palindrome"); // Tells user it isn't a palindrome
        }
    }
}

