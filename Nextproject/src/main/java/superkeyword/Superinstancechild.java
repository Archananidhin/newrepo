package superkeyword;

public class Superinstancechild extends Supeinstanceparent
{
String color="Blue";
public void display()
{
	System.out.println(super.color);
}
public static void main(String[] args) {
		// TODO Auto-generated method stub
Superinstancechild obj=new Superinstancechild();
System.out.println(obj.color);
obj.display();
}

}
