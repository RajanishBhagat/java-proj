package foundation.beginning.flowcontrol;

public class ForEachLoop
{
    public static void main(String[] args) {

        // create an array
        int[] numbers = {3, 7, 5, -5};
        int sum = 0;

        // iterating through the array
        for (int number: numbers) {
           sum = sum + number;
        }
        System.out.println("Sum => " + sum);



        // Difference between for loop and for each loop

        char[] vowels = {'a', 'e', 'i', 'o', 'u'};

        // iterating through an array using a for loop
        for (int i = 0; i < vowels.length; ++ i) {
            System.out.println(vowels[i]);
        }

        // iterating through an array using the for-each loop
        for (char item: vowels) {
            System.out.println(item);
        }
    }
}
