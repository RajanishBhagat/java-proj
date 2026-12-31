package interviewquestions;

import java.util.HashSet;

public class ArrayQues
{
    static void reverseArray()
    {
        int[] arr = {1, 2, 3, 4, 5};

        System.out.print("Reversed Array: ");

        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }
    static void removeDuplicateNumberFromArray()
    {
        int[] arr = {1, 2, 3, 2, 4, 1, 5};

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        System.out.println("Array after removing duplicates: " + set);
    }

    static void duplicateNumberInArray()
    {
        int[] arr = {1, 2, 3, 2, 4, 5, 1};

        System.out.println("Duplicate elements:");

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println(arr[i]);
                    break;
                }
            }
        }
    }

    static void mergeArray()
    {
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {4, 5, 6};

        int[] merged = new int[arr1.length + arr2.length];

        for (int i = 0; i < arr1.length; i++) {
            merged[i] = arr1[i];
        }

        for (int i = 0; i < arr2.length; i++) {
            merged[arr1.length + i] = arr2[i];
        }

        System.out.print("Merged Array: ");

        for (int i : merged) {
            System.out.print(i + " ");
        }
    }

    static void sortArray()
    {
        int[] arr = {5, 2, 8, 1, 3};

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    static void findMissingNumberInArray()
    {
        int[] arr = {1, 2, 4, 5};

        int n = arr.length + 1;

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        for (int i = 1; i <= n; i++) {
            if (!set.contains(i)) {
                System.out.println("Missing number: " + i);
                break;
            }
        }
    }

    static void rotateArray()
    {
        int[] arr = {1, 2, 3, 4, 5};
        int k = 2;

        int[] temp = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            temp[(i + arr.length - k) % arr.length] = arr[i];
        }

        for (int num : temp) {
            System.out.print(num + " ");
        }
    }

    public static void main(String[] args)
    {
        duplicateNumberInArray();
    }
}
