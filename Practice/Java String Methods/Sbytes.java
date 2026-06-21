import java.io.*;
public class Sbytes
{
	public static void main(String[] args)
	{
      String s = "Hello";
	  byte[] a1 = s.getBytes();
	  System.out.println("Default Charset encoding:");
	  for(byte b: a1)
	  {
		  System.out.println(b);
	  }
	  
	  System.out.println("\nUTF-16 Charset encoding:");
	  try 
	  {
		  byte[] a2 = s.getBytes("UTF-16BE");
	      for(byte b1: a2)
		{
		  System.out.println(b1);
	    }
	  byte[] a3 = s.getBytes("UTF-16BE");
	  System.out.println("nUTF-16 Charset encoding:");
	  for(byte b2: a3)
	  {
		  System.out.println(b2);
	  }
	  }
	  catch(UnsupportedEncodingException ex)
	  {
		  System.out.println("Unsupported character set"+ex);
	  }
	}
}