package exceptionpack;

public class Program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*int a=23;
int b=0;
int div =a/b;
System.out.println(div); */
		
	/*	int a[]= {2,5,8};
		for (int i =0;i<=3;i++)
		{
		System.out.println(a[i]);	
		} */
		
		/*String s= null;
		System.out.println(s.length());*/
		
		try {
		String d = "sun";
		char f = d.charAt(5);
		System.out.println(f);
		}
		catch(StringIndexOutOfBoundsException d)
		{
			System.out.println("handle");
		}
		finally
		{
		System.out.println(" exist code ");	
		}
		
	}

}
