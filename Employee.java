/*Create a class Employee with data members empId, name, and salary.
Include a parameterized constructor to initialize the values and display them using a method.*/
import java.util.*;
class Employee 
{
    int salary;
    String name, empId;
    public Employee(int s,String n,String id)
    {
        salary=s;
        name=n;
        empId=id;
    }
    void display()
    {
        System.out.println("Name "+name);
        System.out.println("EmployeeID "+empId);
        System.out.println("Salary "+salary);
    }
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter Name, salary, Employee-ID ");
        String name = in.nextLine();
        int s=in.nextInt();
        String ID = in.next();
        Employee obj=new Employee(s,name,ID);
        obj.display();
    }
}

