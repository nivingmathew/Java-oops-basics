package cdac;

public class RoomBooking 
{

	void calculateCost(int days) 
	{
		System.out.println(days * 1000);
	}

	void calculateCost(int days, double costPerDay) 
	{
		System.out.println(days * costPerDay);
	}

	void calculateCost(int days, double costPerDay, double foodCharges) 
	{
		System.out.println((days * costPerDay) + foodCharges);
	}
}

class TestRoomBooking 
{
	public static void main(String[] args) 
	{
		RoomBooking rb = new RoomBooking();
		rb.calculateCost(4);
		rb.calculateCost(4, 1500.0);
		rb.calculateCost(4, 1500.0, 800.0);
	}
}
