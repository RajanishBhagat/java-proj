package oops.oopsbasics.thiskeyword;

/**
 * - With the help of this keyword, We can access instance variable and instance method.
 * - Call the Current Class Method
 * - Call the Current Class Constructor (this())
 * - Pass the Current Object as a Method Argument
 *
 * Quick Summary
 *   this → Current object.
 *   this.field → Call/Refers to an instance variable.
 *   this.method() → Calls another instance method with in a same class.
 *   this() → Calls another constructor of the same class.
 *   return this → Returns the current object (often used for method chaining).
 */
public class ThisDemo
{
    int num = 100;   // Instance variable

    void disp()
    {
        int num = 200;  // Local variable
        System.out.println(num);
        System.out.println(this.num);
    }

    void show()
    {
        System.out.println("-------------------");
        this.disp();  // Call the Current Class Method
    }

    public static void main(String args[])
    {
        ThisDemo obj = new ThisDemo();
               obj.disp();
               obj.show();
    }
}
