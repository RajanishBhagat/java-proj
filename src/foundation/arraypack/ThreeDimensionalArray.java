package foundation.arraypack;

public class ThreeDimensionalArray
{
    public static void main(String[] args) {

        // test is a 3d array
        int[][][] a = {
                {
                        {1, -2, 3},
                        {2, 3, 4}
                },
                {
                        {-4, -5, 6, 9},
                        {1},
                        {2, 3}
                }
        };

        // calculate the length of each row
//        System.out.println("Length of row 1: " + a[0][0].length);
//        System.out.println("Length of row 2: " + a[0][1].length);
//        System.out.println("Length of row 3: " + a[1][0].length);
//        System.out.println("Length of row 3: " + a[1][1].length);
//        System.out.println("Length of row 3: " + a[1][2].length);

        for (int[][] array2D: a) {
            for (int[] array1D: array2D) {
                System.out.println("\n");
                for(int item: array1D) {
                    System.out.print(item +"\t");
                }
            }
        }
    }
}
