package inheritenceassignment;

public class Salarycomponents extends Salaryinput
{
	double hra,pf;
	public void calculate()
	{
		hra=0.05*basicpay;
		pf=0.20*basicpay;
		System.out.println(" HRA = "+hra);
	System.out.println("PF = "+pf);
	}
}
