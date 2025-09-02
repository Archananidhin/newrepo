package Arrayassignment;

public class Sumtwoarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a[][]= {{10,20},{40,30}};
int sum=0;
for(int r=0;r<a.length;r++)
{
	for(int c=0;c<a[r].length;c++)
	{
		sum+=a[r][c];
	}
}
System.out.println(" Sum of first array is "+sum);
int b[][]= {{35,85},{90,70},{10,50}};
int sum1=0;
for(int r1=0;r1<b.length;r1++)
{
	for(int c1=0;c1<b[r1].length;c1++)
	{
		sum1+=b[r1][c1];
	}
}
System.out.println(" Sum of second array is "+sum1);
int totsum=sum1+sum;
System.out.println(" Total sum of two array is "+ totsum);
	}

}
