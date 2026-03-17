package cdac;

class Account 
{
    String accountNumber;
    String customerName;

    Account(String accountNumber, String customerName) 
    {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
    }

    void displayAccountInfo() 
    {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + customerName);
    }
}

class SavingsAccount extends Account 
{
    double interestRate;

    SavingsAccount(String accountNumber, String customerName, double interestRate) 
    {
        super(accountNumber, customerName);
        this.interestRate = interestRate;
    }

    void calculateInterest() 
    {
        displayAccountInfo();
        System.out.println("Interest Rate: " + (int)interestRate + "%");
    }
}

class CurrentAccount extends Account 
{
    double overdraftLimit;

    CurrentAccount(String accountNumber, String customerName, double overdraftLimit) 
    {
        super(accountNumber, customerName);
        this.overdraftLimit = overdraftLimit;
    }

    void displayOverdraftLimit() 
    {
        displayAccountInfo();
        System.out.println("Overdraft Limit: " + (int)overdraftLimit);
    }
}

public class TestAccount
{
    public static void main(String[] args) 
    {
        SavingsAccount sa = new SavingsAccount("12345", "Kumar", 5);
        sa.calculateInterest();
        
        System.out.println("and");
        
        CurrentAccount ca = new CurrentAccount("66666", "Meena", 50000);
        ca.displayOverdraftLimit();
    }
}
