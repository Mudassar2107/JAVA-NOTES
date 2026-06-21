public class Sformat3
{
	public static void main(String[] args)
	{
		String s1 = String.format("%d", 25); // int value
		String s2 = String.format("%s", "Mudassar Sayeed"); // string
		String s3 = String.format("%f", 18.52); // float value
		String s4 = String.format("%x", 589); // hexadecimal value
		String s5 = String.format("%c", 'M'); // char value
		String s6 = String.format("%o", 200); // octal value
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		System.out.println(s4);
		System.out.println(s5);
		System.out.println(s6);
	}
}