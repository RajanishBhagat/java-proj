package oops.encapsulation;

/**
 * Encapsulation is an OOPs concept where data and related behaviour is combined, together in a single unit.
 * Encapsulation means hiding the internal data(variables) and providing controlled access through methods.
 *
 * - How to achieve encapsulation :-
 *    1. By making data as private member
 *    2. By provide public getter/setter methods
 *
 *
 * Advantages of Encapsulation:
 *   1. Data hiding (Prevent direct access)
 *   2. Security (Validate data before updating)
 */

class EncapsulateData
{
    private String empName;
    private int empId;

    public void setEmpName(String empName)
    {
       this.empName = empName;
    }

    public void setEmpId(int empId)
    {
        this.empId = empId;
    }

    public String getEmpName()
    {
        return empName;
    }

    public int getEmpId()
    {
        return empId;
    }

}

public class Demo
{
    public static void main(String args[])
    {
        EncapsulateData data = new EncapsulateData();
          data.setEmpName("Raj");
          data.setEmpId(101);
        System.out.println("Employee Name " + data.getEmpName());
        System.out.println("Employee Id " + data.getEmpId());
    }
}
