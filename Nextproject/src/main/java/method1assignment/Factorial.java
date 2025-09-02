package method1assignment;
import java.util.Scanner;
public class Factorial 
{
public static void Factorial()
{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a number");
	int number = sc.nextInt();
	int fact = 1;
	for(int i=1;i<=number;i++)
	{
	fact = fact*i;
	}
	System.out.println("Factorial of the number is "+fact);
}
	public static void main(String[] args)
	{
		Factorial();
	}

}
