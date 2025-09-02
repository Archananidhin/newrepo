package abstractassignment;

public abstract class Employee 
{
double paymentperhour;
public Employee(double paymentperhour)
{
this.paymentperhour=paymentperhour;
}
abstract double calculatesalary();
}
