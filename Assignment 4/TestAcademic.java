package cdac;

class Student 
{
    int rollNo;
    String name;

    Student(int rollNo, String name) 
    {
        this.rollNo = rollNo;
        this.name = name;
    }

    void displayStudent() 
    {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
    }
}

class Exam extends Student 
{
    int mark1;
    int mark2;

    Exam(int rollNo, String name, int mark1, int mark2) 
    {
        super(rollNo, name);
        this.mark1 = mark1;
        this.mark2 = mark2;
    }

    void displayMarks() 
    {
        displayStudent();
        System.out.println("Marks: " + mark1 + " " + mark2);
    }
}

class Result extends Exam 
{
    Result(int rollNo, String name, int mark1, int mark2) 
    {
        super(rollNo, name, mark1, mark2);
    }

    int calculateTotal() 
    {
        return mark1 + mark2;
    }

    void displayResult() 
    {
        displayStudent();
        System.out.println("Marks: " + mark1 + " " + mark2);
        System.out.println("Total Marks: " + calculateTotal());
    }
}

public class TestAcademic
{
    public static void main(String[] args) 
    {
        Result r = new Result(21, "Arun", 85, 90);
        r.displayResult();
    }
}