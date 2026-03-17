package cdac;

abstract class Employee 
{
    int empId;
    String name;

    Employee(int empId, String name) 
    {
        this.empId = empId;
        this.name = name;
    }

    abstract void calculateSalary();

    void displayEmployee() 
    {
        System.out.println(empId + " " + name);
    }
}

class FullTimeEmployee extends Employee 
{
    double basic;
    double HRA;
    double allowance;

    FullTimeEmployee(int empId, String name, double basic, double HRA, double allowance) 
    {
        super(empId, name);
        this.basic = basic;
        this.HRA = HRA;
        this.allowance = allowance;
    }

    void calculateSalary() 
    {
        double salary = basic + HRA + allowance;
        displayEmployee();
        System.out.println(salary);
    }
}

class ContractEmployee extends Employee 
{
    int hoursWorked;
    double ratePerHour;

    ContractEmployee(int empId, String name, int hoursWorked, double ratePerHour) 
    {
        super(empId, name);
        this.hoursWorked = hoursWorked;
        this.ratePerHour = ratePerHour;
    }

    void calculateSalary() 
    {
        double salary = hoursWorked * ratePerHour;
        displayEmployee();
        System.out.println(salary);
    }
}

class TestEmployeeSalary 
{
    public static void main(String[] args) 
    {
        FullTimeEmployee fte = new FullTimeEmployee(101, "Vaibhav", 40000.0, 8000.0, 5000.0);
        fte.calculateSalary();
        System.out.println();

        ContractEmployee ce = new ContractEmployee(102, "Nivin", 160, 500.0);
        ce.calculateSalary();
    }
}
