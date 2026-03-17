package cdac;

interface Rental 
{
    void rentVehicle(int days);
    void calculateRent(int days);
    void displayDetails();
}

class Car implements Rental 
{
    int vehicleId;
    String vehicleName;
    double rentPerDay;

    Car(int vehicleId, String vehicleName, double rentPerDay) 
    {
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.rentPerDay = rentPerDay;
    }

    public void displayDetails() 
    {
        System.out.println(vehicleId + " " + vehicleName);
    }

    public void calculateRent(int days) 
    {
        double rent = days * rentPerDay;
        if (days > 5) 
        {
            rent = rent - (rent * 0.10);
        }
        System.out.println(rent);
    }

    public void rentVehicle(int days) 
    {
        displayDetails();
        calculateRent(days);
    }
}

class Bike implements Rental 
{
    int vehicleId;
    String vehicleName;
    double rentPerDay;

    Bike(int vehicleId, String vehicleName, double rentPerDay) 
    {
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.rentPerDay = rentPerDay;
    }

    public void displayDetails() 
    {
        System.out.println(vehicleId + " " + vehicleName);
    }

    public void calculateRent(int days) 
    {
        double rent = days * rentPerDay;
        if (days > 3) 
        {
            rent = rent - (rent * 0.05);
        }
        System.out.println(rent);
    }

    public void rentVehicle(int days) 
    {
        displayDetails();
        calculateRent(days);
    }
}

class TestRental 
{
    public static void main(String[] args) 
    {
        Car c = new Car(1001, "Bmw", 1500.0);
        c.rentVehicle(6);
        System.out.println();

        Bike b = new Bike(2001, "Splendor", 500.0);
        b.rentVehicle(4);
    }
}
