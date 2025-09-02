package method1assignment;
import java.util.Scanner;
public class Palindrome
{
	public static int reversenumber(int num)
	{
		int reverse =0;
		for(int i=num;i>0;i=i/10)
		{
		int digit = i%10;
		reverse=reverse*10+digit;
		}
		return reverse;
	}
public static void CheckPalindrome()
{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a number:");
	int num=sc.nextInt();
	int rev = reversenumber(num);
	if(num==rev)
	{
		System.out.println("The given number is a palindrome");
	}
	else
	{
		System.out.println("The given number is not a palindrome");
	}
	sc.close();
}
	public static void main(String[] args) 
	{
	CheckPalindrome();	

	}

}
