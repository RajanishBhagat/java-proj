package oopsadvance.wrapperclass;

/**
 * Varargs (Variable Arguments) in Java allow a method to accept zero or more arguments of the same type.
 * If we donot know how many arguments, We will pass into method in that case varargs is the better approach
 * Internally, varargs are treated as an array
 *  Syntax :   returnType methodName(dataType... variableName)
 *
 *  ... → 3dots used with varargs known as Ellipsis operator
 * Varargs must always be the last parameter.
 * Syntax :   returnType methodName(dataType var, dataType... variableName)
 *
 * varargs provide flexibility by allowing methods to accept any number of arguments without explicitly creating an array.
 *
 */
public class VarArgsDemo
{
    static int sum(int... nums) {
        int total = 0;

        for (int n : nums) {
            total += n;
        }

        return total;
    }

    static void disp(String name, int... marks )
    {
        System.out.println("Name is => " + name);

        for(int mark : marks)
        {
            System.out.print(mark + ", ");
        }
    }

    public static void main(String[] args) {

        System.out.println(sum());
        System.out.println(sum(10));
        System.out.println(sum(10, 20, 30));

        VarArgsDemo.disp("Hello", 10,20,30,40,50);
    }
}
