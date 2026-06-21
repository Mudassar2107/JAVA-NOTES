public class Svlue2
{
	public static void main(String[] args)
	{
		int i = 100; // int value
		float f = 15.25f; // float value
		long l = 122l; // long value
		double d = 2224.25; // double value
		char c = 'A'; // char value
		char[] array = {'a','b','c'}; // char array
		
		// converting.
		String s1 = String.valueOf(i);
		
		String s2 = String.valueOf(f);
		
		String s3 = String.valueOf(l);
		
		String s4 = String.valueOf(d);
		
		String s5 = String.valueOf(c);
		
		String s6 = String.valueOf(array);
		
		
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		System.out.println(s4);
		System.out.println(s5);
		System.out.println(s6);
	}
}