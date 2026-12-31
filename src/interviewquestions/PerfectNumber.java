package interviewquestions;

/**
 * A perfect number is a number whose sum of its proper divisors (excluding the number itself) is equal to the number.
 * Example:
          6 → Divisors: 1, 2, 3
          1 + 2 + 3 = 6
 * 28 → Perfect Number (1 + 2 + 4 + 7 + 14 = 28)
 */

public class PerfectNumber
{
    public static void main(String args[])
    {
        int num = 6;
        int sum = 0;

        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }

        if (sum == num)
            System.out.println("Perfect Number");
        else
            System.out.println("Not a Perfect Number");
    }
}
