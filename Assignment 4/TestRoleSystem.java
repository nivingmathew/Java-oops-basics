package cdac;


class EmployeeRole 
{
    int empId;
    String empName;

    EmployeeRole(int empId, String empName) 
    {
        this.empId = empId;
        this.empName = empName;
    }

    void displayEmployee() 
    {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + empName);
    }
}

class Developer extends EmployeeRole 
{
    String programmingLanguage;

    Developer(int empId, String empName, String programmingLanguage) 
    {
        super(empId, empName);
        this.programmingLanguage = programmingLanguage;
    }

    void showDeveloperDetails() 
    {
        displayEmployee();
        System.out.println("Programming Language: " + programmingLanguage);
    }
}

class Tester extends EmployeeRole 
{
    String testingTool;

    Tester(int empId, String empName, String testingTool) 
    {
        super(empId, empName);
        this.testingTool = testingTool;
    }

    void showTesterDetails() 
    {
        displayEmployee();
        System.out.println("Testing Tool: " + testingTool);
    }
}

public class TestRoleSystem 
{
    public static void main(String[] args) 
    {
        Developer d = new Developer(201, "Rahul", "Java");
        d.showDeveloperDetails();
        
        System.out.println("and");
        
        Tester t = new Tester(301, "Sneha", "Selenium");
        t.showTesterDetails();
    }
}
