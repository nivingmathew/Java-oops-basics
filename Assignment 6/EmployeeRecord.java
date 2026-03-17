package cdac;

import java.util.HashMap;
import java.util.Map;

class Employee 
{
    int empId;
    String empName;
    String department;
    float salary;

    public Employee(int empId, String empName, String department, float salary) 
    {
        this.empId = empId;
        this.empName = empName;
        this.department = department;
        this.salary = salary;
    }

    void displayEmployee() 
    {
        System.out.println(empId + " " + empName + " " + department + " " + salary);
    }
}

public class EmployeeRecord
{
    public static void main(String[] args) 
    {
        HashMap<Integer, Employee> hm = new HashMap<>();

        Employee e1 = new Employee(1001, "Nathan", "IT", 60000);
        Employee e2 = new Employee(1002, "Vaibhav", "HR", 50000);

        hm.put(e1.empId, e1);
        hm.put(e2.empId, e2);

        for (Map.Entry<Integer, Employee> m : hm.entrySet()) 
        {
            m.getValue().displayEmployee();
        }
        System.out.println();

        int searchId = 1001;
        if (hm.containsKey(searchId)) 
        {
            hm.get(searchId).displayEmployee();
        }
        System.out.println();

        int updateId = 1002;
        if (hm.containsKey(updateId)) 
        {
            Employee emp = hm.get(updateId);
            emp.salary = 55000;
        }

        int deleteId = 1001;
        hm.remove(deleteId);

        for (Integer key : hm.keySet()) 
        {
            System.out.println(key);
        }
        System.out.println();

        for (Employee emp : hm.values()) 
        {
            emp.displayEmployee();
        }
    }
}
