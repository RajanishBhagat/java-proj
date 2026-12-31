package foundation.beginning.basic;

/**
 * Java Keywords : Keywords are predefined, reserved words used in Java programming that have special meanings to the compiler.
 *                 Java having almost 50 keywords
 *
 * Java identifiers : Identifiers are the name given to variables, classes, methods, etc. Consider the above code.
 *                    For ex :  int score;   here score the variable name
 * Rules for Naming an Identifier :
 *    Identifiers cannot be a keyword.
 *    Identifiers are case-sensitive.
 *    It can have a sequence of letters and digits. However, it must begin with a letter, $ or _.
 *    It's a convention to start an identifier with a letter rather and $ or _.
 *    Whitespaces are not allowed.
 *    Similarly, The first letter of an identifier cannot be a digit and you cannot use symbols such as @, #, and so on
 *
 */

public class FirstDemo
{
   public static void main(String args[])
   {
       System.out.println("Hello World");
   }
}

/**
 * class is the keyword with the help of that we are creating the class.
 * => class is a blueprint of Object.
 * public : Access specifier
 * static : Non access specifier
 * void main(String args[]) =>
 *        void is the return type of method.
 *        main : Our programs executions always starts from main method and also known as entry point in java.
 *        If we don't have  the main method in a program in that case program can be compiled but can't execute.
 *.       String is the predefined class in java.
 *
 * System : predefined class in java.
 *  .     : member access operator
 *  out.  : static variable of printstream class
 *  .     : member access operator
 *  println("Hello World") : predefined method of print stream class.
 */

 /*. javac and java are executable command, it can be executed from where there it is stored.
      if you want to execute this command from anywhere in the computer for that sake we copy the address
      of that  exc into the path variable.
  */