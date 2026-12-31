package foundation.arraypack;

import java.util.Arrays;

public class CopyArray
{
    public static void main(String[] args) {



        int [] source = {1, 2, 3, 4, 5, 6};
        int [] destination = new int[source.length];

        // iterate and copy elements from source to destination
        for (int i = 0; i < source.length; i++) {
            destination[i] = source[i];
        }
        System.out.println(Arrays.toString(destination));

//        // Copying Arrays Using copyOfRange() method
        int[] arr = {2, 3, 12, 4, 12, -2};
        int[] destination1 = Arrays.copyOfRange(arr, 0, arr.length);
        System.out.println("destination1 = " + Arrays.toString(destination1));

//        // copying from index 2 to 5 (5 is not included)
//        int[] destination2 = Arrays.copyOfRange(arr, 2, 5);
//        System.out.println("destination2 = " + Arrays.toString(destination2));
    }
}
