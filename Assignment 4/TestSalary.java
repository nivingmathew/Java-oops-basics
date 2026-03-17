package cdac;
class Employee 
{
    int empId;
    String name;
    double basicSalary;

    Employee(int empId, String name, double basicSalary) 
    {
        this.empId = empId;
        this.name = name;
        this.basicSalary = basicSalary;
    }
    void displayEmployeeDetails() 
    {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + (int)basicSalary);
    }
}
class Manager extends Employee 
{
    double bonus;

    Manager(int empId, String name, double basicSalary, double bonus) 
    {
        super(empId, name, basicSalary);
        this.bonus = bonus;
    }

    void calculateSalary() 
    {
        displayEmployeeDetails();
        System.out.println("Bonus: " + (int)bonus);
        System.out.println("Total Salary: " + (int)(basicSalary + bonus));
    }
}
public class TestSalary 
{
    public static void main(String[] args) 
    {
        Manager m = new Manager(101, "Ravi", 50000, 10000);
        m.calculateSalary();
    }
}
