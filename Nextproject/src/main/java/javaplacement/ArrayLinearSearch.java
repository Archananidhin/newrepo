package javaplacement;

public class ArrayLinearSearch {

	public static void main(String[] args)
	{
		int a[]={10,20,30,40};
		int target=30;
		boolean found=false;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==target)
			{
				System.out.println("Element found at index "+i);
				found=true;
				break;
			}
		}
		if(!found)
		{
			System.out.println("element not found");
		}
	}

}
