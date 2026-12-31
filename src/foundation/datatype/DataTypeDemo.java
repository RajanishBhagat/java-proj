package foundation.datatype;


/**
 * A data type defines the type and size of data that can be stored in a variable.
 * There are 2 type of DataType (
 *     1. Primitive Type/Value Type
 *     2. Non-Primitive Type/Reference Type
 *
 * In Java, a character value is enclosed in single quotes (' '), whereas a String value is enclosed in double quotes (" ").
 *
 * */

public class DataTypeDemo
{
    public static void main(String args[])
    {
        char gender = 'M';
        String name = "Rajanish";
        int age = 32;
        double height = 5.7;
        boolean flag = true;

        System.out.println(gender);
        System.out.println("Name is = " + name);
        System.out.println("Age is = " + age);
        System.out.println("Height is = " + height + ", AND " + "Flag = " + flag);
    }
}

/**
 * Note : When we don't assign any value to integer's variable then it took bydefault value 0
 *      Similar for float 0.0 and for String  Null
 */