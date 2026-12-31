package foundation.beginning.operators;

/**
 * Logical operators are used to check whether an expression is true or false.
 * They are used in decision-making.
 */
public class LogicalOperators
{
    public static void main(String[] args) {

        // && (Logical AND) operator
        System.out.println((5 > 3) && (8 > 5));  // true
        System.out.println((5 > 3) && (8 < 5));  // false

        // || (Logical OR) operator
        System.out.println((5 < 3) || (8 > 5));  // true
        System.out.println((5 > 3) || (8 < 5));  // true
        System.out.println((5 < 3) || (8 < 5));  // false

        // ! (Logical NOT) operator
        System.out.println(!(5 == 3));  // true
        System.out.println(!(5 > 3));  // false
    }
}
