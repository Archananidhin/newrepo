package method2assignment;

public class Average 
{
public int average(int a,int b,int c)
{
	int avg = (a+b+c)/3;
	return avg;
}
public float average(float s,float t, float r)
{
	float avrg = (s+t+r)/3;
	return avrg;
}
	public static void main(String[] args) 
	{
		Average obj = new Average();
		int avgint= obj.average(6, 8, 5);
		System.out.println("Average of given integer numbers is "+avgint);
float avgfloat = obj.average(4.05f, 5.89f, 4.09f);
System.out.println("Average of given float numbers is "+avgfloat);
	}

}
