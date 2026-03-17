package cdac;

import java.util.LinkedList;
import java.util.Queue;

class Patient 
{
    int patientId;
    String patientName;
    String disease;

    public Patient(int patientId, String patientName, String disease) 
    {
        this.patientId = patientId;
        this.patientName = patientName;
        this.disease = disease;
    }

    void displayPatient() 
    {
        System.out.println(patientId + " " + patientName + " " + disease);
    }
}

public class HospitalQueue
{
    public static void main(String[] args) 
    {
        Queue<Patient> q = new LinkedList<>();

        q.add(new Patient(1001, "Nivin", "Fever"));
        q.add(new Patient(1002, "Durga", "Cough"));

        Patient served = q.poll();
        if (served != null) 
        {
            served.displayPatient();
        }
        System.out.println();

        Patient next = q.peek();
        if (next != null) 
        {
            next.displayPatient();
        }
        System.out.println();

        for (Patient p : q) 
        {
            p.displayPatient();
        }
    }
}
