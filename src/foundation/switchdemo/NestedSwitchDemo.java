public class NestedSwitchDemo
{
    public static void main(String[] args)
    {
        int department = 1;
        int employee = 2;

        switch (department) {

            case 1: System.out.println("IT Department");

                    switch (employee)
                    {

                        case 1:
                            System.out.println("Employee: Rahul");
                            break;

                        case 2:
                            System.out.println("Employee: Amit");
                            break;
                    }
                break;

            case 2:
                System.out.println("HR Department");
                break;
        }

    }
}
