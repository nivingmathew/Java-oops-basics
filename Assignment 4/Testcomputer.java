package cdac;


class Processor 
{
    String processorName;
    double speed;

    public Processor(String processorName, double speed) 
    {
        this.processorName = processorName;
        this.speed = speed;
    }
}
class Computer 
{
    String brand;
    String model;
    Processor processor;

    public Computer(String brand, String model, Processor processor) 
    {
        this.brand = brand;
        this.model = model;
        this.processor = processor;
    }

    void displayComputerDetails() 
    {
        System.out.println(brand + " " + model);
        System.out.println(processor.processorName + " " + processor.speed + " GHz");
    }
}

public class Testcomputer 
{
    public static void main(String[] args) 
    {
        Processor p = new Processor("M5", 5);
        Computer c = new Computer("Apple", "Air", p);
        c.displayComputerDetails();
    }
}
