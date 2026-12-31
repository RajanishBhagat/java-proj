package interviewquestions;

import java.util.Scanner;

/**
 * An Armstrong number is a number that is equal to the sum of its own digits,
 * where each digit is raised to the power of the number of digits.
 Example 1: 153
     153 has 3 digits.
             1^3 + 5^3 + 3^3
             =1+125+27=153      (So, 153 is an Armstrong number.)

 Example 1: 9474
 9474 has 4 digits.
 9^4 + 4^4 + 7^4 + 4^4
 6561+256+2401+256=9474      (So, 9474 is an Armstrong number.)

 *
 * Keep in mind
         int quotient = 1 / 10;   // 0
         int remainder = 1 % 10;  // 1
 *
 **/

public class Armstrong
{
    public static void main(String args[])
    {
        
            System.out.println("Ënter 3 Digit Number");
            Scanner scanner = new Scanner(System.in);
            int number = scanner.nextInt();
            int num = number;
            int n = 0;
            int sum = 0;
            int rem = 0;
            // used to check count of digit
            while ( num > 0 )
            {
                num = num / 10;
                n++;
            }

            num = number;
            while (num>0)
            {
                rem = num%10;
                sum += Math.pow(rem,n);
                num = num/10;
            }

            if (number == sum)
            {
                System.out.println("Armstrong Number");
            }
            else
            {
                System.out.println("Not Armstrong");
            }

             scanner.close();
    }
}
