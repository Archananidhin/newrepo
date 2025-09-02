package method2assignment;

import java.util.Scanner;

public class Area
{
public static double area(double radius)
{
	double circle = 3.14*radius*radius;
	return circle;
}
public static int area(int length,int breadth)
{
	int rectangle = length*breadth;
	return rectangle;
}
public static int area(int side)
{
	int square = side*side;
	return square;
}

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the radius of circle");
		double r = sc.nextDouble();
	System.out.println("Area of circle is "+area(r));	
    
	System.out.println("Enter the length of rectangle");
	int l = sc.nextInt();
	System.out.println("Enter the breadth of rectangle");
	int b = sc.nextInt();
	System.out.println("Area of the rectangle is "+area(l,b));
	
	System.out.println("Enter the side of the square");
	int s = sc.nextInt();
	System.out.println("Area of the square is "+area(s));
	
	sc.close();
	}

}
