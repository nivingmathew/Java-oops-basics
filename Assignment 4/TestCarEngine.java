package cdac;
class Engine 
{
    String engineNumber;
    String engineType;

    public Engine(String engineNumber, String engineType) 
    {
        this.engineNumber = engineNumber;
        this.engineType = engineType;
    }
}
class CarWithEngine 
{
    String carModel;
    String brand;
    Engine engine;

    public CarWithEngine(String carModel, String brand, Engine engine) 
    {
        this.carModel = carModel;
        this.brand = brand;
        this.engine = engine;
    }

    void displayCarDetails() 
    {
        System.out.println(carModel + " " + brand);
        System.out.println(engine.engineNumber + " " + engine.engineType);
    }
}
public class TestCarEngine 
{
    public static void main(String[] args) 
    {
        Engine e = new Engine("E007", "vtech");
        CarWithEngine c = new CarWithEngine("city", "Honda", e);
        c.displayCarDetails();
    }
}
