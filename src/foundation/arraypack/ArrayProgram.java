package foundation.arraypack;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayProgram
{
    int sum = 0;
    void  calculateAverage()
    {
        int [] arr = {9,12,24,43};

        for ( int i = 0; i<arr.length; i++)
            sum = sum + arr[i];

        float  average  = sum/arr.length;
        System.out.println("Sum is " +sum +"and Average is " +average);
    }

    void basicArray()
    {
        String a[] = new String[] { "A", "B", "C", "D" };
        System.out.println(Arrays.toString(a));    // Output : [A, B, C, D]
        System.out.println(Arrays.asList(a));      // Output : [A, B, C, D]

    }

    void sortArray()
    {
        /**Sorting an array
         *Compare the first two elements of the array
         *If the first element is greater than the second swap them.
         *Then, compare 2nd and 3rd elements if the second element is greater than the 3rd swap them.
         *Repeat this till the end of the array.
         *After sorting an array print the 1st element from the end of the array.
         */

            int temp, size;
            int array[] = {10, 20, 25, 63, 96, 57};
            size = array.length;

            for(int i = 0; i<size; i++ )
            {
                for(int j = i+1; j<size; j++)
                {
                    if(array[i]>array[j])        //this line of code only used to make ascending order.  if i will write like  if(array[i]<array[j])  work for descending order
                    {
                        temp = array[i];
                        array[i] = array[j];
                        array[j] = temp;
                    }
                }
                System.out.println(array[i]);
            }

            System.out.println("largest element is:: "+array[size-1]);

            System.out.println("Second largest element is:: "+array[size-2]);

            System.out.println("shortest  element is:: "+array[0]);

            System.out.println("shortest  element is:: "+array[1]);

    }

   void findLargestNumber()
   {
       int array[] = {10, 20, 25, 63, 96, 57};
       int size = array.length;
       Arrays.sort(array);
       System.out.println("sorted Array ::"+Arrays.toString(array));
       System.out.println("largest element is ::" + array[size-1]);
   }

   void findDuplicateElement()
   {
       int temp, size;
       int array[] = {10, 20, 25, 63, 25, 96, 57};
       size = array.length;

       for(int i = 0; i<size; i++ ){
           for(int j = i+1; j<size; j++)
           {
               if(array[i] == array[j])
               {
                   System.out.println("Duplicate element is = " + array[j]);
               }
           }

       }
   }

   void takeArrayValues()
   {
       Scanner sc=new Scanner(System.in);
       System.out.print("Enter the number of elements you want to store: ");
       int n=sc.nextInt();

       int[] array = new int[n];  // created the Array
       System.out.println("Enter the elements of the array: ");
       for(int i=0; i<n; i++)
       {
           array[i]=sc.nextInt();
       }

       System.out.println("Array elements are: ");

       for (int i=0; i<n; i++)
       {
           System.out.println(array[i]);
       }


   }

    public static void main(String[] args)
    {

        ArrayProgram array = new ArrayProgram();
          array.takeArrayValues();



    }
}
