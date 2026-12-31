package oopsadvance.java8topics.methodandconstructorreferance.contructorreferance;

interface EmpInterface
{
    Employee get(int id, String name, String designation);
}

class Employee
{
    private int id;
    private String name;
    private String designation;

    public Employee(int id, String name, String designation) {
        this.id = id;
        this.name = name;
        this.designation = designation;
    }

    @Override
    public String toString() {
        return "Employee{" + "id=" + id + ", name='" + name + '\'' +  ", designation='" + designation + '\'' +  '}';
    }
}

public class Example
{
    public static void main(String args[])
    {
            EmpInterface ei =     Employee :: new;
           System.out.println(ei.get(101,"Raj","SSE"));
    }
}
