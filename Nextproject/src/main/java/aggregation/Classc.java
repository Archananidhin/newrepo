package aggregation;

public class Classc 
{
	String name;
	int no;
	Classp ref;
public Classc (String name,int no,Classp ref)
{
	this.name=name;
	this.no=no;
this.ref=ref;
}
public void display()
{
	System.out.println(name+no);
	System.out.println(ref.i+ref.s);
}
	public static void main(String[] args) {
Classp obj1 = new Classp("science",85);
Classc obj = new Classc("English",45,obj1);
obj.display();
	}

}
