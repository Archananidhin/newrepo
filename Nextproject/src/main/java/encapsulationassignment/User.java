package encapsulationassignment;

public class User
{
	public static void main(String[] args)
	{
	Bank obj = new Bank();
	int enteredpin = 1987;
	double withdrawalamount = 300000;
	obj.setpin(enteredpin);
	if(obj.validatepin())
	{
		obj.withdraw(withdrawalamount);
	}
	else
	{
		System.out.println(" Invalid pin");
		System.out.println(" Access Denied");
	}
	}

}
