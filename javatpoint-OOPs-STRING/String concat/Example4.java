//Java String concat() Method Example 4
// a java program that shows how to add a string
// at the begining of another string

public class Example4
{
	public static void main(String[] args)
	{
		String s = "Country";
		
// we have add teh string "India is my" before teh string s.
// also observe that a string literal can also invoke the concat() method

        String s2 = "India is my ".concat(s);

		System.out.println(s2);
	}
} 