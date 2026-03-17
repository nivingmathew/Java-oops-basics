package cdac;

public class FoodOrder 
{

	int orderId;
	String customerName;

	FoodOrder(int orderId, String customerName) 
	{
		this.orderId = orderId;
		this.customerName = customerName;
	}

	void calculateBill(double price) 
	{
		System.out.println(orderId + " " + customerName + " " + price);
	}
}

class DineInOrder extends FoodOrder 
{

	DineInOrder(int orderId, String customerName) 
	{
		super(orderId, customerName);
	}

	void calculateBill(double price) 
	{
		double total = price + (price * 0.05);
		System.out.println(orderId + " " + customerName);
		System.out.println("Dine In");
		System.out.println(total);
	}
}

class TakeAwayOrder extends FoodOrder 
{

	TakeAwayOrder(int orderId, String customerName) 
	{
		super(orderId, customerName);
	}

	void calculateBill(double price) 
	{
		double total = price + 20.0;
		System.out.println(orderId + " " + customerName);
		System.out.println("Take Away");
		System.out.println(total);
	}
}

class HomeDeliveryOrder extends FoodOrder 
{

	HomeDeliveryOrder(int orderId, String customerName) 
	{
		super(orderId, customerName);
	}

	void calculateBill(double price) 
	{
		double total = price + 50.0;
		System.out.println(orderId + " " + customerName);
		System.out.println("Home Delivery");
		System.out.println(total);
	}
}

class TestFoodOrder 
{
	public static void main(String[] args) 
	{
		DineInOrder d = new DineInOrder(101, "Durga");
		d.calculateBill(500.0);
		System.out.println();

		HomeDeliveryOrder h = new HomeDeliveryOrder(102, "Vaibhav");
		h.calculateBill(500.0);
	}
}
