package foundation.beginning.operators;

public class Operator
{
    static int speed = 80; //Assignement Operator
    static int num = 10 + 30;
    public static void main(String[] args) {
        int Ten = 10;
        int Twenty = 20;
        int Thirty = 30;
        boolean Output_1 = true;
        boolean Output_2 = false;
        boolean bValue;
        int iValue;
        System.out.println(speed);
        System.out.println(num);
        System.out.println("<<<<<<Going to use Relational Operator >>>>>>>>>>");
        System.out.println(" Ten > Twenty ==> " + (Ten > Twenty)); //false
        System.out.println(" Twenty > Ten ==> " + (Twenty > Ten)); //true
        System.out.println(" Ten <= Twenty ==> " + (Ten <= Twenty)); //true
        System.out.println("<<<<<<Going to use logical operator >>>>>>>>>>>");
        System.out.println("Check if both the boolean variables are true : " + (Output_1 && Output_2));
        System.out.println("Check if even one of the boolean varibale is true : " + (Output_1 || Output_2));
        System.out.println("Change the state of the Output_1 to false : " + (!Output_1));
        System.out.println("<<<<<<Going to use Conditional Operator >>>>>>>>>>>>>>>");
        bValue = (Thirty == Twenty + Ten) ? true: false;
        System.out.println( "The boolean value of the variable 'bValue' is : " +  bValue ); //true
        iValue = ((Thirty == Twenty + Ten)) ? 50: 100;
        System.out.println( "The int Value of the variable iValue is : " + iValue ); //50
        //This is a use of Not Logical Operator
        iValue = (!(Thirty == Twenty + Ten)) ? 50: 100;
        System.out.println( "The int Value of the variable iValue is : " + iValue ); //100
    }
}
