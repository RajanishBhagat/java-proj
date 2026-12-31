package foundation.beginning.operators;

public class TernaryOperators
{
    public static void main(String[] args) {


        /** The ternary operator (conditional operator) is shorthand for the if-then-else statement.
         *  variable = Expression ? expression1 : expression2
         *  Here's how it works.
         *          If the Expression is true, expression1 is assigned to the variable.
         *          If the Expression is false, expression2 is assigned to the variable.
         */


        int februaryDays = 29;
        // ternary operator
        String var = (februaryDays == 28) ? "Not a leap year" : "Leap year";
        System.out.println(var);

    }
}
