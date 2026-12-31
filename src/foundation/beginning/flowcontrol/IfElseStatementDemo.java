package foundation.beginning.flowcontrol;

public class IfElseStatementDemo
{
    public static void main(String args[])
    {
        int number = 10;
        // checks if number is less than 0
        if (number < 0) {
            System.out.println("The number is negative.");
        }
        else {
            System.out.println("Statement outside if block");
        }

        // if statement with String
        String language = "Java";
        if (language == "Java") {
            System.out.println("Best Programming Language");
        }

       //Java if...else...if Statement
        int num = 0;

        // checks if number is greater than 0
        if (num > 0) {
            System.out.println("The number is positive.");
        }

        // checks if number is less than 0
        else if (num < 0) {
            System.out.println("The number is negative.");
        }
        // if both condition is false
        else {
            System.out.println("The number is 0.");
        }

       // Nested if...else Statement
        // declaring double type variables
        Double n1 = -1.0, n2 = 4.5, n3 = -5.3, largest;

        // checks if n1 is greater than or equal to n2
        if (n1 >= n2) {

            // if...else statement inside the if block
            // checks if n1 is greater than or equal to n3
            if (n1 >= n3) {
                largest = n1;
            }

            else {
                largest = n3;
            }
        } else {

            // if..else statement inside else block
            // checks if n2 is greater than or equal to n3
            if (n2 >= n3) {
                largest = n2;
            }

            else {
                largest = n3;
            }
        }

        System.out.println("Largest Number: " + largest);
    }
}
