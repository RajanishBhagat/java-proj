package foundation.beginning.operators;

/**
 * Operators in Java can be classified into 5 types:
 *  1. Arithmetic Operators
 *       - addition operator (+)
 *       - subtraction operator (-)
 *       - multiplication operator (*)
 *       - division operator (/)
 *       - modulo operator (%)
 *
 *  2. Assignment Operators
 *
 *  3. Relational Operators
 *
 *  4. Logical Operators
 *
 *  5. Unary Operators
 *
 *  6. Bitwise Operators
 *
 * Unary : Takes one argument.   (These operators appear before (prefix) its argument or after (postfix) its argument.)
 * Binary : Takes two arguments.  (These operators appear between its arguments.)
 * Ternary : Takes three arguments.  (These operators appear between its arguments.)
 *
 * Different types of Operators in java
 * Assignment Operators : =
 * Arithmetic Operators : - + * / % ++ --
 * Relational Operators : > < >= <= == !=
 * Logical Operators : && || & | ! ^
 * Logical operators return a true or false value based on the state of the Variables.Each argument to a logical operator must be a boolean data type, and the result is always a boolean data type.
 * Conditional Operator : ?
 * The conditional operator is the only operator that takes three arguments in Java. The conditional operator is equivalent to if-else statement. It is also known as the ternary operator.
 * Syntax =>>   variable = (expression) ? value if true : value if false
 * Bit wise Operator : & | ^ >> >>>
 * Compound Assignment Operators :  += -= *= /= %=
 *
 *
 *
 *
 */
public class ArithmeticOperators
{
    public static void main(String args[])
    {
        // Arithmetic Operators => There are 5 type of operato
        int a = 12, b = 5;     // declare variables

        // addition operator
        System.out.println("a + b = " + (a + b));

        // subtraction operator
        System.out.println("a - b = " + (a - b));

        // multiplication operator
        System.out.println("a * b = " + (a * b));

        // division operator
        System.out.println("a / b = " + (a / b));

        // modulo operator
        System.out.println("a % b = " + (a % b));

    }
}
