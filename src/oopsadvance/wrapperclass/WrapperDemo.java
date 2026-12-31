package oopsadvance.wrapperclass;

/**
 * Wrapper class is basically used to provide a way of wrapping primitive values in an object so that a primitive can be treated as object.
 * A Wrapper Class is a class that wraps a primitive data type into an object.
 * Java provides a wrapper class for each primitive type so that primitives can be used where objects are required (such as in collections, generics, and APIs).
 *
 * Primitive Types and Their Wrapper Classes
 * | Primitive Type | Wrapper Class |
 * | -------------- | ------------- |
 * | `byte`         | `Byte`        |
 * | `short`        | `Short`       |
 * | `int`          | `Integer`     |
 * | `long`         | `Long`        |
 * | `float`        | `Float`       |
 * | `double`       | `Double`      |
 * | `char`         | `Character`   |
 * | `boolean`      | `Boolean`     |
 *
 * Why Do We Need Wrapper Classes?
 *      Primitive data types are not objects, so they cannot be used in many Java features.
 *
 * Wrapper classes are useful for:
 *        Using collections like ArrayList, HashMap
 *        Generics (List<Integer>)
 *        Converting between Strings and numbers
 *        Utility methods (e.g., parseInt(), compare(), max())
 *        Autoboxing and Unboxing
 *
 * Common Wrapper Class Methods
 * | Method          | Description                   |
 * | --------------- | ----------------------------- |
 * | `parseInt()`    | Converts `String` to `int`    |
 * | `valueOf()`     | Returns a wrapper object      |
 * | `toString()`    | Converts value to `String`    |
 * | `compare()`     | Compares two values           |
 * | `max()`         | Returns the larger value      |
 * | `min()`         | Returns the smaller value     |
 * | `sum()`         | Returns the sum               |
 * | `intValue()`    | Converts wrapper to primitive |
 * | `doubleValue()` | Converts wrapper to `double`  |
 *
 * The valueOf() method is a static method provided by wrapper classes
 *
 *
 *
 */
public class WrapperDemo
{
    public static void main(String[] args) {

        int num = 10;
        // Autoboxing => Automatic conversion from a primitive to its wrapper object.
        Integer obj = num;

        System.out.println(obj);


        Integer obj1 = 50;
        // AutoUnboxing => Automatic conversion from a wrapper object to a primitive.
        int num2 = obj1;
        System.out.println(num2);

       //Integer.parseInt() is specifically used to convert numeric strings within the int range
       // String to Integer
        String str = "200";
        int num3 = Integer.parseInt(str);
        System.out.println(num3 + 100);

       // Integer to String
        int num4 = 150;
        String str2 = String.valueOf(num4);
        System.out.println(str2);


        // Some useful methods
        Integer a = 10;
        Integer b = 20;

        System.out.println(Integer.max(a, b));
        System.out.println(Integer.min(a, b));
        System.out.println(Integer.sum(a, b));
        System.out.println(Integer.compare(a, b));

        // Examples of valueOf() method

        int numr = 100;
        Integer objr = Integer.valueOf(numr);
        System.out.println(objr);


        String st = "250";
        Integer ob = Integer.valueOf(st);
        System.out.println(ob);


        Integer num1 = Integer.valueOf("20");
        Integer num5 = Integer.valueOf("30");
        int sum = num1 + num5;

        Double d = Double.valueOf("15.75");
        Boolean bl = Boolean.valueOf("true");
        Long l = Long.valueOf("5000");


    }
}
