package method2assignment;

import java.util.Scanner;

public class StudentGrade 
{
public class student
{
	String name;
	int m1,m2,m3;

student(String n,int a,int b,int c)
{
	name=n;
	m1=a;
	m2=b;
	m3=c;
}
int totalmark()
{
	int t = m1+m2+m3;
	return t;
}
String grade()
{
	int total=totalmark();
	
	if(total>80)
	{
		return "A";
	}
	else if(total>=50)
	{
		return "B";
	}
	else if(total>=30)
	{
		return "C";
	}
	else
	{
		return "Fail";
	}
}

}

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		StudentGrade obj = new StudentGrade();
		
		System.out.println("Enter name of first student:");
		String name1=sc.nextLine();
		System.out.println("Enter the mark of student "+name1+":");
		int mk1 = sc.nextInt();
		int mk2 = sc.nextInt();
		int mk3 = sc.nextInt();
		student s1 = obj.new student(name1,mk1,mk2,mk3);
		
		sc.nextLine();
		
		System.out.println("Enter name of second student:");
		String name2=sc.nextLine();
		System.out.println("Enter the mark of student "+name2+":");
		int mr1 = sc.nextInt();
		int mr2=sc.nextInt();
		int mr3=sc.nextInt();
		student s2 = obj.new student(name2,mr1,mr2,mr3);
		
		System.out.println("Total mark of student "+s1.name+" is "+s1.totalmark());
		System.out.println("Grade obtained by student "+s1.name+" is "+s1.grade());
		System.out.println("Total mark of student "+s2.name+" is "+s2.totalmark());
	System.out.println("Grade obtained by student "+s2.name+" is "+s2.grade());
	}

}
