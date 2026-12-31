package interviewquestions;

public class LeapYear
{
    static void findLeapYear(int year)
    {
        if (year % 4 == 0) {
            System.out.println("Leap Year");
        } else {
            System.out.println("Not a Leap Year");
        }
    }
    public static void main(String args[])
    {
        findLeapYear(2024);
    }
}
