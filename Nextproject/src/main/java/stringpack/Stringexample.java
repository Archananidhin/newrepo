package stringpack;

public class Stringexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s=" Archana";
String j = new String( "hello archana");
System.out.println(s);
System.out.println(j);
//chart-to return character in the string at index position
System.out.println(s.charAt(5));
//length-to return the length of a string	
System.out.println(s.length());
//concat- to add two strings
System.out.println(s.concat(j));
//contains- to check weather a character/word is present in the string

System.out.println(s.contains(s));
System.out.println(s.contains("n"));
//touppercase - to convert lower case to upper case
System.out.println(s.toUpperCase());
//tolowercase-to convert uppercase to lowercase
System.out.println(s.toLowerCase());
//equal-to compare if 2 strings are equal
System.out.println(s.equals(j));
String v = "java";
String w = "Java";
String x = "java";
System.out.println(w.equals(x));
System.out.println(w.equals(v));
//equalsignorecase - to ignore the case
System.out.println(w.equalsIgnoreCase(v));
String a = new String("java");	
System.out.println(v.equals(a));
System.out.println(v==a);
	//equal operator = check content
//equal method = checks for memory location
System.out.println(v==x);
//isempty - to check whether the string is empty(boolean)	
	System.out.println(a.isEmpty());
	String b ="";
	System.out.println(b.isEmpty());
//valueof - convert datatype to string
	int c = 45;
	System.out.println(String.valueOf(c));
	}

}
