public class Copyvl
{
	public static void main(String[] args)
	{
		char[] d = {'a','b','c','d','e','f','g','h','i','j','k'};
		String s1 = "Text";
		String s2 = "String";
		
		// variation 1: string copyValueOf(char[] data)
		s1 = s1.copyValueOf(d);
		System.out.println("s1 after copy: " + s1);
		
		// variation 2: string copyValueOf(char[] data, int offset, int count)
		s2 = s2.copyValueOf(d, 5, 3 );
		System.out.println("s2 after copy: " + s2);
	}
}