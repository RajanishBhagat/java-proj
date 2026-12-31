package oopsadvance.lamdaexpression.lambdause;

public class MainSumInter
{
    public static void main(String args [] )
    {
        // Take Example with other functional interface

        SumInter i = (int a, int b)->
        {
            return a + b;
        };

        System.out.println("Addition => " + i.add(10,30));
    }
}
