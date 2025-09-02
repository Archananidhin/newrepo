package aggregation;

public class Childclass {
	String subject;
	int rollno;
	Classparent ref; // here aggregation takeplace
public Childclass(String subject,int rollno,Classparent ref)
{
	this.rollno=rollno;
	this.subject=subject;
	this.ref=ref;
}
public void display()
{
	System.out.println(subject+" + "+rollno);
System.out.println(ref.name+ref.marks);
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Classparent obj1=new Classparent(" archana ",60);
		Childclass obj = new Childclass(" maths ",80,obj1);
obj.display();
	}

}
