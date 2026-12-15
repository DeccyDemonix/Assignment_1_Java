/**
 * This program will calculate the Area of a Right Triangle
 * The program will ask about what the height and base is of the Right Triangle then will give you the answer
 * Made by: Declan Paul
 * Date Sept 17, 2026
 */
package assign1;
import java.util.Scanner; // Putting a scanner into the code
public class Q1 {
public static void main(String[] args) {
    Scanner Userinput = new Scanner(System.in); // getting the scanner object

    System.out.print("Please enter the base and height of a Right Angle Triangle \n"); //user giving the base of Right Triangle
    double dBase = Userinput.nextDouble();// Takes the user answer for the base
    double dHeight = Userinput.nextDouble(); // Takes the user answer for the height

    double dArea = Math.round((0.5 * dBase) * dHeight * 100.0) / 100.0; // Calculating the area of the Right Triangle
    System.out.println("The area of this Right Triangle is " + dArea); // Giving the area to the user
}}


