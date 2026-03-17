package cdac;

public class Ride 
{

	int rideId;
	String passengerName;

	Ride(int rideId, String passengerName) 
	{
		this.rideId = rideId;
		this.passengerName = passengerName;
	}

	void calculateFare(double distance) 
	{
		System.out.println(rideId + " " + passengerName + " " + distance);
	}
}

class BikeRide extends Ride 
{

	BikeRide(int rideId, String passengerName) 
	{
		super(rideId, passengerName);
	}

	void calculateFare(double distance) 
	{
		double fare = distance * 5.0;
		System.out.println(rideId + " " + passengerName);
		System.out.println(distance);
		System.out.println(fare);
	}
}

class CabRide extends Ride 
{

	CabRide(int rideId, String passengerName) 
	{
		super(rideId, passengerName);
	}

	void calculateFare(double distance) 
	{
		double fare = distance * 15.0 + 50.0;
		System.out.println(rideId + " " + passengerName);
		System.out.println(distance);
		System.out.println(fare);
	}
}

class AutoRide extends Ride 
{

	AutoRide(int rideId, String passengerName) 
	{
		super(rideId, passengerName);
	}

	void calculateFare(double distance) 
	{
		double fare = distance * 10.0;
		System.out.println(rideId + " " + passengerName);
		System.out.println(distance);
		System.out.println(fare);
	}
}

class TestRide 
{
	public static void main(String[] args) 
	{
		CabRide c = new CabRide(201, "Nivin");
		c.calculateFare(12.5);
		System.out.println();

		BikeRide b = new BikeRide(202, "Vaibhav");
		b.calculateFare(5.0);
	}
}