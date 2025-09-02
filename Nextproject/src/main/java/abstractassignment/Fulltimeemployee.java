package abstractassignment;

public class Fulltimeemployee extends Employee
{

	public Fulltimeemployee(double paymentperhour) 
	{
		super(paymentperhour);
		
	}

	public static void main(String[] args)
	{
		Fulltimeemployee obj = new Fulltimeemployee(500);
		System.out.println(" Full time employee salary is "+ obj.calculatesalary());
		Contractor obj1 = new Contractor(450,6);
		System.out.println(" Contractor salary is "+ obj1.calculatesalary());
	}

	@Override
	double calculatesalary()
	{
		double fulltimesalary = paymentperhour*8;
		return fulltimesalary;
	}

}
