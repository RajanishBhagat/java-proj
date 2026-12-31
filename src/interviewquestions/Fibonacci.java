package interviewquestions;

import java.util.Scanner;

// The Fibonacci series is a sequence in which each number is the sum of the previous two numbers.
// 0 1 1 2 3 5 8 13 21 34 ...

public class Fibonacci
{
    static void getFibonacciSeries(int num)
    {
        int a = 0, b = 1;

        for(int i = 0; i <num; i++)
        {
            System.out.print(a + " ");

            int c = a + b;
            a = b;
            b = c;
        }
    }
    public static void main(String[] args)
    {

        Scanner s = new Scanner(System.in);
        System.out.print("Enter value of n:");
        getFibonacciSeries(s.nextInt());

    }
}
