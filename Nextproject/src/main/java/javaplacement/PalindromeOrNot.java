package javaplacement;

public class PalindromeOrNot {
	
	public static void main(String[] args) 
	{
	int num=123;
	int orginal=num;
	int rev=0;
	
	while(num>0)	
	{
	int digit = num%10;
	rev=rev*10+digit;
	num=num/10;
	}
	if(orginal==rev)
	{
	System.out.println("Given number is palindrome");
	}
	else
	{
		System.out.println("Given number is not palindrome");
	}
	}
}
