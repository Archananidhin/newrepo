package stringpack;

public class Stringbuildereg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
StringBuilder sb= new StringBuilder("hello");
System.out.println(sb);
sb.append("world");
System.out.println(sb);
sb.insert(5,"new");
System.out.println(sb);
sb.delete(5,10);
System.out.println(sb);
sb.replace(6, 11, "null");
System.out.println(sb);
sb.reverse();
System.out.println(sb);
	}

}
