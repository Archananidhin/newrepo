package acessspecifierprgrm;

public class Acessclass 
{
public void pubshow()
{
	System.out.println(" This is the public method");
}
private void prishow()
{
	System.out.println(" This is the private method");
}
protected void proshow()
{
	System.out.println(" This is the protected method");
}
void defshow()
{
	System.out.println(" This is default show ");
}
public static void main(String[] args) {
		// TODO Auto-generated method stub
Acessclass obj = new Acessclass();
obj.prishow();
obj.proshow();
obj.pubshow();
obj.defshow();
	}

}
