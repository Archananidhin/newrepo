package javaplacement;

public class ArmstrongOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int n=153;
int orginal =n;
int sum=0;
while(n!=0)
{
	int digit=n%10;
	sum=sum+(digit*digit*digit);
	n=n/10;
}
if(sum==orginal)
{
	System.out.println(orginal+" is Amstrong");
}
else{
	System.out.println(orginal+ " is not armstrong");
}
	}

}
