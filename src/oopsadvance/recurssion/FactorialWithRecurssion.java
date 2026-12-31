package oopsadvance.recurssion;

public class FactorialWithRecurssion
{
    public  int fact(int n)
    {
        if(n>1)
        {
            return n * fact(n-1);
        }
        else {
            return n;
        }
    }

    public static void main(String args [])
    {

        FactorialWithRecurssion fwc = new FactorialWithRecurssion();
         int factorialNumber =  fwc.fact(5);
        System.out.println("Factorial Number => " + factorialNumber);
    }
}
