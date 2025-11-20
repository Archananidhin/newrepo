package javaplacement;

public class OccurenceOfCharacterInString {

	public static void main(String[] args) {
		
String s="Banana";
char tar='a';
int count=0;
for(int i=0;i<s.length();i++)
{
if(s.charAt(i)==tar)
{
	count++;
}
}
System.out.println("character "+tar+" occurs "+count+" times");
	}

}
