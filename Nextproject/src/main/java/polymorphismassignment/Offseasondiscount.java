package polymorphismassignment;

public class Offseasondiscount extends Onseasondiscount 
{
	@Override
public void discount(double price)
{
	super.discount(price);
	double discountprice = price-(price*0.15);
	System.out.println(" Offseason price after 15% discount is "+discountprice);
}
	public static void main(String[] args)
	{
		double amount = 2000;
	Offseasondiscount obj=new Offseasondiscount();
	obj.discount(amount);

	}

}
