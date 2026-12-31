package foundation.typecasting;

/**
 * There are 2 type of testing
 * 1. Implicit Conversion/Upcasting/Broadning/Widening
 *   => When we assign lower data type value to higher data type variable
 *   Ex :  int x = 32;
 *         double y = x;
 *
 *   Ex : int num = 10
 *        float data = num (Widening)
 *   Output : 10.0
 *
 *
 * 2. Explicit Conversion/DownCasting/Narrwoing
 *   => When we try to assign the higher data type value to the lower data type variable
 *   Ex :  double a = 356.78;
 *         int b = (int)a;
 *
 *   Ex : int var = 2.8(wrong)
 *        int var = (int)2.8;(Narrwoing)
 *   Output : 2
 *
 * Long occupied 8 byte where float is occupied 4 byte but if we assign the long type to float variable that process is known as explicit conversion.
 * In this case java send the data from the long to float in the exponential and mantis form.
 *
 * Note : All float type value by default comes in the double datatype. whereas all integer type value always comes in the int type.
 *       float var = 2.3 ( will give error)
 *       double var = 2.3 ( correct )
 *       float var = (flat)2.3
 *       float var = 2.3f
 *       float var = 2.3F
 *
 */
public class TypeCastingDemo
{
    public static void main(String[] args) {

    //  Implicit Conversion/Upcasting/Broadning/Widening
        // create int type variable
        int num = 10;
        System.out.println("The integer value: " + num);

        // convert into double type
        double data = num;
        System.out.println("The double value: " + data);

    //  Explicit Conversion/DownCasting/Narrwoing
        // create double type variable
        double num1 = 2.88;
        System.out.println("The double value: " + num1);

        // convert into int type
        int data1 = (int)num1;
        System.out.println("The integer value: " + data1);

    //   Example 1: Type conversion from int to String using String.valueOf(var)

        int num2 = 10;
        String data2 = String.valueOf(num2);
        System.out.println("The string value is: " + data2); // Output => 10

    // Example 2: Type conversion from String to int  using Integer.parseInt(var)
        String data3 = "10";
        int num3 = Integer.parseInt(data3);
        System.out.println("The integer value is: " + num3); // Output => 10

    // Note: If the string variable cannot be converted into the integer variable then an exception named NumberFormatException occurs.

    //  Example 1: Java Program to Convert int to char
        // create int variables
        int var1 = 80;
        int var2 = 81;

        // convert int to char
        // typecasting
        char a = (char)var1;
        char b = (char)var2;

        // print value
        System.out.println(a);    // P
        System.out.println(b);    // Q

    // Example 2: Java Program to Convert int into object of Long using valueof()
        // create int variables
        int q = 251;
        // convert to an object of Long
        // using valueOf()
        Long obj = Long.valueOf(q);

        System.out.println(obj);
    }
}
