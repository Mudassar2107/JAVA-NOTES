//Java String class getBytes() Method Example 3
//import statement
import java.io.*;

public class Example3
{
	public static void main(String[] args)
	{
		//input string
		String s1 = "Welcome to Javatpoint";
		System.out.println("The input String is");
		System.out.println(s1 + "\n");
		
		//inside try block enconding is
		//being done using different charsets
		try
		{
			//16 - bit UCS Transformation format
			byte[] byteArr = s1.getBytes("UTF-16");
			System.out.println("After converted into UTF-16 the String is: ");
			
			for(int j=0; j<byteArr.length; j++)
			{
				System.out.print(byteArr[j]);
			}
			
			System.out.println("\n");
			
			// Big Endian byte order, 16 - bit UCS Transformation format
			byte[] byteArr1 = s1.getBytes("UTF-16BE");
			System.out.println("After converted into UTF-16BE the String is: ");
			
			for(int j=0; j<byteArr1.length; j++)
			{
				System.out.print(byteArr1[j]);
			}
			
			System.out.println("\n");
			
			// ISO Latin Alphabet
			byte[] byteArr2 = s1.getBytes("ISO-8859-1");
			System.out.println("After converted into ISO-8859-1 the String is: ");
			
			for(int j=0; j<byteArr2.length; j++)
			{
				System.out.print(byteArr2[j]);
			}
			
			System.out.println("\n");
			
			// Little Endian byte order, 16 - bit UCS Transformation format
			byte[] byteArr3 = s1.getBytes("UTF-16LE");
			System.out.println("After converted into UTF-16LE the String is: ");
			
			for(int j=0; j<byteArr3.length; j++)
			{
				System.out.print(byteArr3[j]);
			}
		}
		
		catch (UnsupportedEncodingException e)
		{
			System.out.println("Unsupported character set" + e);
		}
	}
}