package oopsadvance.io.console;

import java.io.Console;

/**
 *  Console class : console class is used to get the input from keyboard.
 *  How to get the object of a console class :
 *     System class provides a static method named console() that returns the unique() object of console class.
 *  Syntax :
 *     public static Console console();
 *
 *   Method :
 *     1. public String readLine().  => Used to read a single line of text from the console..
 *     2. public char[] readPassword()
 *
 *
 */
public class Demo
{
   public static void main(String args[])
   {
       Console c = System.console();
       System.out.println("Enter user name");
       String name = c.readLine();
       System.out.println("Hello " + name);

       char ch [] = c.readPassword();
       System.out.println("Password is ");
       for(char var : ch)
       {
           System.out.println(var);
       }

   }
}
