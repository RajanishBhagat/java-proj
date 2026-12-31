package oopsadvance.exceptionhanding;


public class Tester
{
    public static void main(String[] args)
    {
        try
        {
            int result = 10 / 0;
            System.out.println(result);
        }
        catch(ArithmeticException e)
        {
            System.out.println("Cannot divide by zero");
        }

        System.out.println("Program continues");


    /*  Multiple catch blocks

       try
        {
            int[] arr = {1,2,3};
            System.out.println(arr[5]);
        }
        catch(ArrayIndexOutOfBoundsException e)
         {
            System.out.println("Invalid array index");
        }
        catch(Exception e)
         {
            System.out.println("Some error occurred");
        }

     */

     /*

     // The finally block is always executed, regardless of whether an exception occurs in the try block or not, also it executes whether the catch block is triggered or skipped.
           Closing database connections
            Closing files
            Resource cleanup


        try
         {
            System.out.println("Try block");
         }
        catch(Exception e)
         {
            System.out.println("Catch block");
        }
        finally
         {
            System.out.println("Finally block");
        }


      */

    }
}
