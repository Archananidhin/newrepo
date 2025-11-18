package javaplacement;

public class SwappingUsingVariable 
{
public static void main(String[] args) 
{
int a= 3;
int b=4;
System.out.println("Before swap: "+" a="+a+" b="+b);
int temp;
temp=a;
a=b;
b=temp;
System.out.println("After swap: "+" a="+a+" b="+b);
	}

}
