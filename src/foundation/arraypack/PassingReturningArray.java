package foundation.arraypack;

public class PassingReturningArray
{
    public static void Print_Array(String []array)    //This accept Array as an argument of type String
    {
        for(int i = 0;i<=array.length-1;i++){
            System.out.println("Printing all the values of an Array ==> " + array[i]);
        }
    }


    public static String[] ReturnArray() {
        String [] aArray = {"BMW","AUDI","TOYOTA","SUZUKI","HONDA"};
        return aArray;
    }


    public static void main(String[] args)
    {
        String [] aMake = {"BMW","AUDI","TOYOTA","SUZUKI","HONDA"};   //Declaring an Array
        Print_Array(aMake);  // Calling Print Array method and passing an Array as a parameter

        String[] rArray = ReturnArray();
        for(int i = 0;i<=rArray.length-1;i++){
            System.out.println("Printing all the values of an Array ==> " + rArray[i]);
        }
    }

}
