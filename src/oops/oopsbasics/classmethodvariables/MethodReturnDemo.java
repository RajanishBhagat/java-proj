package oops.oopsbasics.classmethodvariables;

public class MethodReturnDemo
{
    int add(int a, int b) {
        return a + b;
    }

    String getName(String name)
    {
        return name;
    }

    boolean isAdult(int age) {
        return age >= 18;
    }

    int[] getNumbers() {
        return new int[]{10, 20, 30};
    }




    public static void main(String[] args) {

         MethodReturnDemo d = new MethodReturnDemo();
            int result = d.add(10, 20);
            System.out.println(result);

            System.out.println("Name is = " + d.getName("Raj"));

            System.out.println("Adult = " + d.isAdult(18));

            int[] arr = d.getNumbers();
            for (int num : arr) {
                System.out.print(num + ", ");
            }

    }
}
