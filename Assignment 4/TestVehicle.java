package cdac;

class Vehicle 
{
    String vehicleNumber;
    String brand;

    Vehicle(String vehicleNumber, String brand) 
    {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
    }
    void showVehicleInfo() 
    {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
    }
}
class Car extends Vehicle 
{
    double price;

    Car(String vehicleNumber, String brand, double price) 
    {
        super(vehicleNumber, brand);
        this.price = price;
    }

    void displayCarPrice() 
    {
        showVehicleInfo();
        System.out.println("Car Price: " + (int)price);
    }
}
public class TestVehicle 
{
    public static void main(String[] args) 
    {
        Car c = new Car("KA01AB1234", "Toyota", 1500000);
        c.displayCarPrice();
    }
}
