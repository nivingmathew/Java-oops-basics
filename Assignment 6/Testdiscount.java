package cdac;

interface Discount 
{
    void calculateDiscount(double price);
}

class FestivalDiscount implements Discount 
{
    public void calculateDiscount(double price) 
    {
        double discount = price * 0.20;
        double finalPrice = price - discount;
        System.out.println(finalPrice);
    }
}

class SeasonalDiscount implements Discount 
{
    public void calculateDiscount(double price) 
    {
        double discount = price * 0.10;
        double finalPrice = price - discount;
        System.out.println(finalPrice);
    }
}

class Testdiscount 
{
    public static void main(String[] args) 
    {
        FestivalDiscount fd = new FestivalDiscount();
        fd.calculateDiscount(2000.0);
        System.out.println();
        
        SeasonalDiscount sd = new SeasonalDiscount();
        sd.calculateDiscount(2000.0);
    }
}
