/************************************************************
 * Name: Michelle
 * Date: 04/18/2026
 * Assignment: 1.4 Project - User Interactions and I/O
 *
 * Description:
 * This program demonstrates user interaction and input/output
 * by displaying a title, welcome message, integer addition,
 * floating-point subtraction, and a closing message.
 ************************************************************/

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Title line
        System.out.println("Michelle - Week 1 Project - User Interactions and I/O");
        System.out.println();

        // Welcome / instructions
        System.out.println("Welcome to my calculator program.");
        System.out.println("You will enter two integers to add together.");
        System.out.println("Then you will enter two decimal values for subtraction.");
        System.out.println();

        // Integer operation
        System.out.print("Enter the first integer value: ");
        int int1 = input.nextInt();

        System.out.print("Enter the second integer value: ");
        int int2 = input.nextInt();

        int intSum = int1 + int2;

        System.out.printf("The sum of %d and %d is %d.%n", int1, int2, intSum);
        System.out.println();

        // Floating-point operation
        System.out.print("Enter the first floating-point value: ");
        double dbl1 = input.nextDouble();

        System.out.print("Enter the second floating-point value: ");
        double dbl2 = input.nextDouble();

        double difference = dbl2 - dbl1;

        System.out.printf("The result of %.2f - %.2f is %.2f.%n", dbl2, dbl1, difference);
        System.out.println();

        // Closing message
        System.out.println("Thank you for using my calculator program!");

        input.close();
    }
}