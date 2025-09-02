package method1assignment;

import java.util.Scanner;

public class Discount 
{
public static int Totalamount(int price1,int price2,int price3)
{
	int total = price1+price2+price3;
	return total;
}
public static double Checkdiscount(int total)
{
	double Finalamount;
	if(total>5000)
	{
		Finalamount = total-(total*0.20);
		System.out.println("  20% discount is applied ");
	}
	else
	{
		Finalamount = total;
		System.out.println(" No discount applied ");
	}
	return Finalamount;
}
	public static void main(String[] args) 
	{
	Scanner sc = new Scanner(System.in);

	System.out.println("Enter price of first item:");
	int price1=sc.nextInt();
	
	System.out.println("Enter price of second item:");
	int price2 = sc.nextInt();
	
	System.out.println("Enter the price of third item:");
	int price3 =sc.nextInt();
	
	int total=Totalamount(price1,price2,price3);
	System.out.println("Total amount before discont:"+total);
	
	double Finalamount = Checkdiscount(total);
	System.out.println("Final amount to pay:"+Finalamount);
	
	sc.close();
	}

}
