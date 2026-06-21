//Java String equals() Method Example 4
public class Example4
{
	public static void main(String[] args)
	{
		String s1 = "a";
		String s2 = "123";
		String s3 = "45.89";
		String s4 = "false";
		Character c = new Character('a');
		Integer i = new Integer(123);
		Float f = new Float(45.89);
		Boolean b = new Boolean(false);
		System.out.println(s1.equals(c));
		System.out.println(s2.equals(i));
		System.out.println(s3.equals(f));
		System.out.println(s4.equals(b));
		
		//the above print statements show a false because
		//we are comparing a String with different data types
		//To achieve the true value, we have to convert
		//the different data types into the string using the toString() mthod
		System.out.println(s1.equals(c.toString()));
		System.out.println(s2.equals(i.toString()));
		System.out.println(s3.equals(f.toString()));
		System.out.println(s4.equals(b.toString()));
	}
}
