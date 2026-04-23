
import java.util.ArrayList;
import java.util.List;

abstract class Employee
{
    String name;
    int id;
    Employee(String name,int id)
    {
        this.name=name;
        this.id=id;
    }
    abstract double calculateSalary();
}
public class FullTimeWork extends Employee
{
    double Monthlysalary;

    public FullTimeWork(String name,int id,double Monthlysalary)
    {
        super(name,id);
        this.Monthlysalary=Monthlysalary;
    }

    public double calculateSalary()
    {
        return Monthlysalary;
    } 
}

 class PartTimeWork extends Employee
{
    double workRate,work;

    public PartTimeWork(String name,int id,double workRate,double work)
    {
        super(name,id);
        this.workRate=workRate;
        this.work=work;
    }

    public double calculateSalary()
    {
        return  workRate*work;
    } 
}

class NewClass
{
    public static void main(String[] arg)
    {
         List<Employee> emp=new ArrayList<>();
         emp.add(new FullTimeWork("nagendra", 1, 40000));
         emp.add(new PartTimeWork("nagendraM", 2, 30, 70.0));
         for(Employee emp1:emp)
         {
            System.out.println(emp1.id + "=" + emp1.calculateSalary());
         }
    }
}