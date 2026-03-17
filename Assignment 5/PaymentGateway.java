package cdac;

public class PaymentGateway 
{

	String accountNumber;
	String accountHolderName;

	PaymentGateway(String accountNumber, String accountHolderName) 
	{
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
	}

	void processPayment(double amount) 
	{
		System.out.println(accountNumber + " " + accountHolderName + " " + amount);
	}
}

class CreditCardPayment extends PaymentGateway 
{

	CreditCardPayment(String accountNumber, String accountHolderName) 
	{
		super(accountNumber, accountHolderName);
	}

	void processPayment(double amount) 
	{
		System.out.println(accountNumber + " " + accountHolderName);
		System.out.println("Credit Card");
		System.out.println(amount);
		System.out.println("Payment Successful");
	}
}

class UPIPayment extends PaymentGateway 
{

	UPIPayment(String accountNumber, String accountHolderName) 
	{
		super(accountNumber, accountHolderName);
	}

	void processPayment(double amount) 
	{
		System.out.println(accountNumber + " " + accountHolderName);
		System.out.println("UPI");
		System.out.println(amount);
		System.out.println("Payment Successful");
	}
}

class NetBankingPayment extends PaymentGateway 
{

	NetBankingPayment(String accountNumber, String accountHolderName) 
	{
		super(accountNumber, accountHolderName);
	}

	void processPayment(double amount) 
	{
		System.out.println(accountNumber + " " + accountHolderName);
		System.out.println("Net Banking");
		System.out.println(amount);
		System.out.println("Payment Successful");
	}
}

class TestPayment 
{
	public static void main(String[] args) 
	{
		CreditCardPayment cc = new CreditCardPayment("2026221", "Vaibhav");
		cc.processPayment(5000.0);
		System.out.println();

		UPIPayment upi = new UPIPayment("3333", "Nivin");
		upi.processPayment(1500.0);
	}
}
