package interviewquestions;

/**
 *   lowernumber % highestnumber = Remainder is lowernumber
 *   lowernumber / highestnumber = Quotient is 0
 *
 */
public class SumOfDigit
{
   static void sumOfDigit(int num)
    {
        int rem;
        int sum = 0;
        while( num != 0 )// check number should not equal to zero
        {
            rem = num%10;
            sum = sum + rem;
            num = num/10;
        }
        System.out.println("Sum of Digit = " + sum);
    }

    public static void main(String args[])
    {
        sumOfDigit(43);
    }
}
