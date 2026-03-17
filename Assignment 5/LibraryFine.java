package cdac;

public class LibraryFine 
{

	void calculateFine(int lateDays) 
	{
		System.out.println(lateDays * 2);
	}

	void calculateFine(int lateDays, double finePerDay) 
	{
		System.out.println(lateDays * finePerDay);
	}

	void calculateFine(int lateDays, double finePerDay, double penalty) 
	{
		System.out.println((lateDays * finePerDay) + penalty);
	}
}

class TestLibraryFine 
{
	public static void main(String[] args) 
	{
		LibraryFine lf = new LibraryFine();
		lf.calculateFine(5);
		lf.calculateFine(5, 5.5);
		lf.calculateFine(5, 5.5, 10.0);
	}
}