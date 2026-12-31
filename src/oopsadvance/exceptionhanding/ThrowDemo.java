package oopsadvance.exceptionhanding;

/**
 * throw :  throw keyword is basically, used to explicitly exception throwing. it means with the help of throw keyword we forcefully raise an exception and send the control to the nearest catch for handling.
 *           throw<Exception obj>
 *        -  We always use the object or object reference after throw keyword, it means we never use class name directly after the throw keyword.
 *.       -  Uses :
 *               - forcefully raised and exception(Used to create custom exception(user defined exception))
 *               - Used to customize the message at runtime error.
 */
public class ThrowDemo
{
    static void checkAge(int age)
    {


        if(age < 18) {

            throw new ArithmeticException("Not eligible");

        }


        System.out.println("Eligible");

    }


    public static void main(String[] args)
    {


        checkAge(15);

    }
}
