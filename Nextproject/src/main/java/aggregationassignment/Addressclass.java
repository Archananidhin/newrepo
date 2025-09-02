package aggregationassignment;

public class Addressclass
{
	String city;
	String state;
	int houseno;
	Studentclass ref;
public Addressclass(int houseno,String city, String state,Studentclass ref)
{
	this.houseno=houseno;
	this.city=city;
	this.state=state;
	this.ref=ref;
}
public void display()
{
	System.out.println(" Student name: "+ref.name);
	System.out.println(" Roll no of student: "+ ref.rollno);
System.out.println(" House no: "+houseno);
System.out.println(" City: "+city);
System.out.println(" State: "+state);
}
	public static void main(String[] args) 
	{
		Studentclass obj1 = new Studentclass("Archana",29);
		Addressclass obj = new Addressclass (10,"Thiruvanathapuram","kerala",obj1);
		obj.display();
	}

}
