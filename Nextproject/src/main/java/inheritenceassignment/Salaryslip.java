package inheritenceassignment;

public class Salaryslip extends Salarycalculation
{

	public static void main(String[] args)
	{
		System.out.println("    Salary Slip   ");
		Salaryslip obj = new Salaryslip();
		obj.value(20000, 1000, 5000);
		obj.calculate();
		obj.caltotalsalary();
		;
	}

}
