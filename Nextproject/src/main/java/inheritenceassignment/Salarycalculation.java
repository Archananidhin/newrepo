package inheritenceassignment;

public class Salarycalculation extends Salarycomponents
{
double totalsalary;
public void caltotalsalary()
{
totalsalary=basicpay+hra-pf-deduction+bonus;
System.out.println("Total salary ="+totalsalary);
}
}
