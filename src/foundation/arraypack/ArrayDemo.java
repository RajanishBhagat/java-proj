package foundation.arraypack;

/**
 * array.length : length is a final variable applicable for arrays. With the help of length variable, we can obtain the size of the array.
 * string.length() : length() method is a final variable which is applicable for string objects.
 *                   length() method returns the number of characters presents in the string.
 *
 *
 *
 */
public class ArrayDemo
{
    public static void main(String[] args) {
        String [] aMake = {"BMW","AUDI","TOYOTA","SUZUKI","HONDA"};

        int iLength = aMake.length;   //This is to store the size of the Array
        System.out.println("Length of the Array is ==> " + iLength);

        String sBMW = aMake[0];   //This is to access the first element of an array directly with it's position
        System.out.println("First value of the Array is ==> " + sBMW);

        String sHonda = aMake[iLength-1];   //This is to access the last element of an Array
        System.out.println("Last value of the Array is ==> " + sHonda);

        //This is to print all the element values of an Array
        for(int i = 0;i<=iLength-1;i++){
            System.out.println("The value stored at position "+i+" in aMake array is ==> " + aMake[i]);
        }
    }
}
