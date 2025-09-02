package abstractassignment;

public class Contractor extends Employee
{
int workinghours;
	public Contractor(double paymentperhour, int workinghours)
	{
		super(paymentperhour);
		this.workinghours=workinghours;
	}
	@Override 
	double calculatesalary()
	{
		double contractorsalary = paymentperhour*workinghours;
		return contractorsalary;
	}

}
