package foundation.beginning.operators;

/**
 * Assignment operators are used in Java to assign values to variables
 *
                 Operator	Example.  	Equivalent to
                   =	    a = b;	        a = b;
                  +=	    a += b;	        a = a + b;
                  -=	    a -= b;	        a = a - b;
                  *=	    a *= b;     	a = a * b;
                  /=	    a /= b;     	a = a / b;
                  %=	    a %= b;     	a = a % b

 */


public class AssignmentOperators
{
    public static void main(String[] args) {

        // create variables
        int a = 4;
        int var;

        // assign value using =
        var = a;
        System.out.println("var using =: " + var);  // 4

        // assign value using =+
        var += a;
        System.out.println("var using +=: " + var); // 8

        // assign value using =*
        var *= a;
        System.out.println("var using *=: " + var); // 32
    }
}
