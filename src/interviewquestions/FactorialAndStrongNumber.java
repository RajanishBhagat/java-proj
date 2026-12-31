package interviewquestions;

/**
 *Factorial of a number is the multiplication of all positive integers from 1 to that number.
 * Example:
        5! = 5 × 4 × 3 × 2 × 1 = 120
 *
 * A Strong number is a number where the sum of the factorials of its digits is equal to the original number
 * Example :
             145 = 1! + 4! + 5!
             = 1 + 24 + 120
             = 145
 *
 *
 */
public class FactorialAndStrongNumber
{
    static void findFactorialNumber(int num)
    {
        long fact = 1;
        for (int i = 1; i <= num; i++) {
            fact = fact * i;
        }
        System.out.println("Factorial of " + num + " is : " + fact);
    }


    static void findStrongNumber(int num)
    {
        int original = num;
        int sum = 0;

        while (num > 0) {
            int digit = num % 10;

            int fact = 1;
            for (int i = 1; i <= digit; i++) {
                fact = fact * i;
            }

            sum = sum + fact;
            num = num / 10;
        }

        if (sum == original)
            System.out.println("Strong Number");
        else
            System.out.println("Not a Strong Number");
    }

    public static void main(String args[])
    {
       findFactorialNumber(5);
        //findStrongNumber(145);
    }
}
