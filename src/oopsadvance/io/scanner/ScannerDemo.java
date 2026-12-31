package oopsadvance.io.scanner;

import java.util.Scanner;

/**
 * In Java, Scanner class is a class from the java.util package used to take input from different sources like:
 * Keyboard (user input)
 *        Files
 *        Strings
 *        Streams
 * It reads and parses primitive data types (int, float, double, etc.) and strings.
 *
 *
 *
 */
public class ScannerDemo
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        // next() - Reads single word
        System.out.print("Enter your first name: ");
        String firstName = sc.next();
        System.out.println("First Name: " + firstName);


        // nextLine() - Reads complete line
        sc.nextLine(); // consume leftover newline
        System.out.print("Enter your full address: ");
        String address = sc.nextLine();
        System.out.println("Address: " + address);


        // nextInt() - Reads integer
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        System.out.println("Age: " + age);


        // nextLong() - Reads long value
        System.out.print("Enter your mobile number: ");
        long mobile = sc.nextLong();
        System.out.println("Mobile: " + mobile);


        // nextFloat() - Reads float value
        System.out.print("Enter your height: ");
        float height = sc.nextFloat();
        System.out.println("Height: " + height);


        // nextDouble() - Reads double value
        System.out.print("Enter your salary: ");
        double salary = sc.nextDouble();
        System.out.println("Salary: " + salary);


        // nextBoolean() - Reads boolean value
        System.out.print("Are you employed? (true/false): ");
        boolean employed = sc.nextBoolean();
        System.out.println("Employed: " + employed);


        // hasNextInt() - Checks if next input is integer
        System.out.print("Enter a number: ");

        if (sc.hasNextInt()) {
            int number = sc.nextInt();
            System.out.println("Valid Integer: " + number);
        } else {
            System.out.println("Invalid Integer");
        }


        // delimiter example
        Scanner data = new Scanner("Java,Python,Spring");

        data.useDelimiter(",");

        System.out.println("Using delimiter:");

        while (data.hasNext()) {
            System.out.println(data.next());
        }


        // Closing Scanner
        sc.close();
        data.close();
    }
}
