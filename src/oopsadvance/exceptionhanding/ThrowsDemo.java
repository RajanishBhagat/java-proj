package oopsadvance.exceptionhanding;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/**
 * Throws keyword is basically used to declare the exception that can be thrown by the method.
 * throws is a keyword used in java with a method signature to declare that a method may throw one or more exceptions.
 *  - A method can declare multiple exceptions.
 *
 *  try-catch is used to handle exceptions within the method,
 *  while throws is used to declare exceptions and transfer the handling responsibility to the calling method.
 */
public class ThrowsDemo
{
    void readFile() throws IOException,ArithmeticException, FileNotFoundException
    {
        FileReader file = new FileReader("test.txt");
        System.out.println("File reading");
    }

    public static void main(String[] args)
    {
        ThrowsDemo demo = new ThrowsDemo();
        try
        {
            demo.readFile();
        }
        catch(IOException e)
        {
            System.out.println("File not found");
        }

    }
}
