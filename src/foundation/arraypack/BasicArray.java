package foundation.arraypack;

/**
 * Array is the reference type datatype.
 * Array is the special type of variable in that we can store more than one value of the similar data type.
 * Types of the Array:
 *   1. Single Dimension Array
 *   2. Mutli Dimension Array
 *   3. Jagged Array
 *
 * Steps of the implementation of an Array :
 *  1. Declaration of an Array
 *  2. Instantiation of an Array
 *  3. Initialization of an array
 *
 *  - Declaration of an Array.  =>. datatype [] arrayName;
 *     int arr [];
 *     int [] arr;
 *
 *  - In java at the time of the declaration of an array, We can not specify the size.
 *    Eg. int [5] arr;
 *
 *  - Instantiation of an Array (Object creation of an Array)
 *    int [] arr ;
 *    arr = new int[5];
 *
 *  - Initialization of an array => To assign the value to an array is known as Initialization of an array.
 *     arr[0] = 10;
 *     arr[1] = 20;
 *     --
 *     --
 *     arr[10] = 100;
 *
 * =>> In java, At time of the declaration, We can also assign a value but we can not specify the size.
 *     int [] arr = {10,20,30};    =>Correct
 *     int [3] arr = {10,20,30};   =>Incorrect
 *
 * =>> Arrays are created on dynamic memory by JVM, everything(Variable, Array, Object) is created on dynamic memory only.
 *
 *
 *
 *
 */


public class BasicArray
{
    public static void main(String args[])
    {
        int arr [] = {10,20,30,40,50};
        for( int i=0; i<arr.length; i++)
        {
            System.out.println(arr[i] + "\t");
        }

        System.out.println();
        // Using Enhanced for each loop

        for(int var : arr)
        {
            System.out.println(var);
        }

    }
}


 class NewBasicArray {
    public static void main(String args[])
    {
       int arr [] = new int [10];
          arr[0] = 10;
          arr[1] = 20;
          arr[9] = 30;

        for( int i=0; i<arr.length; i++)
        {
            System.out.println(arr[i] + "\t");   // Output :- 10 20 0 0 0 0 0 0 0 30
        }

    }
}


// Two Dimensional Array
 class TwoDArray
  {
    public static void main(String args[])
    {
        int [][] arr = new int[3][5];
        System.out.println("Number of rows => " + arr.length ); // Output : 3
        System.out.println("Number of column in first row => " + arr[0].length); // Output : 5
        System.out.println("Number of column in first row => " + arr[1].length); // Output : 5

        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[i].length;j++)
            {
                //arr[i][j] = i * j;
                System.out.print(arr[i][j] + "\t");
            }
            System.out.println();
        }
    }
}

/* Jagged Array : Jagged array is also a kind of the multidimensional array.
   When we have the different - different number of the columns in the different - different rows that type of the array
   is known as Jagged array.
*/
 class JaggedArray
{
    public static void main(String args[])
    {
        int [][] arr = new int[3][];
        arr[0] = new int[5];
        arr[1] = new int[3];
        arr[2] = new int[2];
        System.out.println("Number of rows => " + arr.length ); // Output : 5
        System.out.println( arr[0].length + "\t" + arr[1].length + "\t" + arr[2].length);

    }
}




