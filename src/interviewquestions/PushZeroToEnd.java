package interviewquestions;

public class PushZeroToEnd
{
    static void pushZeros(int arr[]) {
        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
    }

    static void pushZero(int arr[])
    {
        int j =0;
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                result[j] = arr[i];
                j++;
            }
        }

        // Print result
        for (int num : result) {
            System.out.print(num + " ");
        }

    }

    public static void main(String args[])
    {
        int arr[] = {1, 9, 8, 4, 0, 0, 2, 7, 0, 6, 0, 9};
        pushZeros(arr);

        System.out.println("Array after pushing zeros to the back: ");

        for(int num : arr)
        {
            System.out.print(num + ", ");
        }
    }
}
