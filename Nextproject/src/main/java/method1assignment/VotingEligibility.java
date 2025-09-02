package method1assignment;

import java.util.Scanner;

public class VotingEligibility 
{
public static boolean Eligibility(int age)
{
	if(age>=18)
	{
		return true;
	}
	else
	{
		return false;
	}
}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please enter your age");
	int age = sc.nextInt();
	
	boolean result = Eligibility(age);
	if(result)
	{
		System.out.println("You are eligible to vote!!!");
	}
	else
	{
		System.out.println("Sorry,you are not eligible to vote!!!");
	}
	sc.close();
	}

}
