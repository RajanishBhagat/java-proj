package interviewquestions;

/**
 * A palindrome number is a number that reads the same forward and backward.
 */
public class ReverseNumberPalindromNumber
{

    static void reverseNumber(int num)
    {
        int rem,  rev = 0;
        while( num != 0 )
        {
            rem = num%10;
            rev = rev * 10 + rem;
            num = num/10;
        }

        System.out.println("Reverse of entered number is : "+rev);
    }

    static void palindromNumber(int num)
    {
        int number = num;
        int rem,  rev = 0;
        while( num != 0 )
        {
            rem = num%10;
            rev = rev * 10 + rem;
            num = num/10;
        }

        if( number == rev)
        {
            System.out.println("Palindrome Number");
        }
        else
        {
            System.out.println("Not Palindrome Number");
        }

    }

    public static void main(String args[])
    {
           palindromNumber(121);
           palindromNumber(1331);
    }
    
}
