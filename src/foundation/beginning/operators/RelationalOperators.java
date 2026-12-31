package foundation.beginning.operators;

/**
 * Relational operators are used to check the relationship between two operands.
 *  Relational operators are used in decision making and loops.
 */
public class RelationalOperators
{
    public static void main(String[] args) {

        // create variables
        int a = 7, b = 11;

        // value of a and b
        System.out.println("a is " + a + " and b is " + b);

        // ==  Is Equal To operator
        System.out.println(a == b);  // false

        // != Not Equal To operator
        System.out.println(a != b);  // true

        // >  Greater Than operator
        System.out.println(a > b);  // false

        // < Less Than operator
        System.out.println(a < b);  // true

        // >= Greater Than or Equal To operator
        System.out.println(a >= b);  // false

        // <= Less Than or Equal To operator
        System.out.println(a <= b);  // true
    }
}
