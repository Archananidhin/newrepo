package method1assignment;
import java.util.Scanner;
public class NameAndAge
{
	static String name;
	static int age;
public static void assignvalue()
{
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter ypur name : ");
	name = sc.nextLine();
	System.out.println("Enter your age : ");
	age = sc.nextInt();
	sc.close();
}
public static void displayvalue()
{
System.out.println("name is "+name);
System.out.println("age is "+age);
}
	public static void main(String[] args)
	{
	assignvalue();
	displayvalue();	
	}

}
