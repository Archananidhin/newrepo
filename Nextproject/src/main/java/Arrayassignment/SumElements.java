package Arrayassignment;

public class SumElements {

	public static void main(String[] args) 
		{
		int a[][]= {{200,100},{500,600}};
		int sum=0;
		for(int r=0;r<a.length;r++)
		{
			for(int c=0;c < a[r].length;c++)
			{
				
		sum+=a[r][c];
		}
			
		}
			System.out.println(" sum of array elements "+ sum);
			
		}
	}
	


