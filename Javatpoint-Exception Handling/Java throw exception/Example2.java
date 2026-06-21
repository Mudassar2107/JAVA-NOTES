//Example 2: Throwing Checked Exception
import java.io.*;

public class Example2
{
	public static void method() throws FileNotFoundException
	{
		FileReader file = new FileReader("C:\\Users\\faizy\\Desktop\\Java\\Javatpoint-Exception Handling\\Java throw exception");
		BufferedReader fileinput = new BufferedReader(file);
		
		throw new FileNotFoundException();
	}
	
	public static void main(String[] agrs)
	{
		try
		{
			method();
		}
		catch(FileNotFoundException e)
		{
			e.printStackTrace();
		}
		System.out.println("Throwing Checked Exception");
	}
}