package cdac;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Student 
{
    int studentId;
    String studentName;
    String course;
    int marks;

    public Student(int studentId, String studentName, String course, int marks) 
    {
        this.studentId = studentId;
        this.studentName = studentName;
        this.course = course;
        this.marks = marks;
    }

    void displayStudent() 
    {
        System.out.println(studentId + " " + studentName + " " + course + " " + marks);
    }
}

class SortByMarks implements Comparator<Student> 
{
    public int compare(Student s1, Student s2) 
    {
        if (s1.marks > s2.marks) 
            return 1;
        else if (s1.marks < s2.marks) 
            return -1;
        else 
            return 0;
    }
}

public class StudentManagementSystem 
{
    public static void main(String[] args) 
    {
        ArrayList<Student> al = new ArrayList<>();

        Student s1 = new Student(101, "Nivin", "Java", 85);
        Student s2 = new Student(102, "Vaibhav", "Database", 92);
        al.add(s1);
        al.add(s2);

        for (Student s : al) 
        {
            s.displayStudent();
        }
        System.out.println();

        int searchId = 101;
        for (Student s : al) 
        {
            if (s.studentId == searchId) 
            {
                s.displayStudent();
            }
        }
        System.out.println();

        int updateId = 102;
        for (Student s : al) 
        {
            if (s.studentId == updateId) 
            {
                s.marks = 95;
            }
        }

        int deleteId = 101;
        int pos = -1;
        for (Student s : al) 
        {
            if (s.studentId == deleteId) 
            {
                pos = al.indexOf(s);
            }
        }
        if (pos != -1) 
        {
            al.remove(pos);
        }

        Collections.sort(al, new SortByMarks());
        
        for (Student s : al) 
        {
            s.displayStudent();
        }
    }
}
