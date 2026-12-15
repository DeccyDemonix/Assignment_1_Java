/**
 * This program will find the sum of an number that is between 100 and 999
 * This program will ask the user to give an number between those numbers then it will break down the value into individual integers,
 * Then adds them up and gives the sum to the user
 * Made By: Declan Paul
 * Date: Sept 17, 2026
 */
package assign1;
import java.util.Scanner; // Putting a scanner into the code
public class Q6 {
public static void main(String[] args){
    System.out.println("Please enter a digit between 100 and 999:"); // Tells user to enter a number between 100 and 999
    Scanner Userinput = new Scanner(System.in); //Getting the scanner object
    int nDigit = Userinput.nextInt(); //User will type in what number they want to

   if (nDigit >= 100 && nDigit <= 999) {
       int nNumber = nDigit % 10; // it will find the remainder of the number the user input
       int nRemainder = nDigit / 10; // It will divide the number the user gave, because of int the number will become an Integer

       int nNumber2 = nRemainder % 10; // After getting nRemainder it do another remainer of the number it got from dividing iDigit by 10
       int nRemainder2 = nRemainder / 10; //It will divide the nRemainder, because of int the number will become an Integer
       int nNumber3 = nRemainder2 % 10;// The first digit of the number is remaining so that what the remainder will be
       int sum = nNumber + nNumber2 + nNumber3; // Adds all remainders together to find the sum
       System.out.println("The sum of the value is " + sum);// System gives the sum to the User
   }
else {
    System.out.println("Given number not in range");
        }
    }
}