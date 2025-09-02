package Arrayassignment;

public class Linearsearcharray
{

	public static void main(String[] args) 
	{
int a[]= {10,50,20,60};
int target=20;
boolean found=false;
for(int i=0;i<a.length;i++)
{
	if(a[i]==target)
	{
		System.out.println("Element found "+i);
	found = true;
	break;
	}
}
	if(!found)
	{
		System.out.println("Element not found");
	}
	}

}
