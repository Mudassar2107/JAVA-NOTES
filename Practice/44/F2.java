// java program to show the usage of flush() method
import java.io.FileOutputStream;
import java.io.IOException;

public class F2
{
	public static void main(String[] agrs) throws IOException
	{
		FileOutputStream out = null;
		String data = "Welcome Mudassar";
		
		try
		{
			out = new FileOutputStream(" flush.txt");
			
			// using write() method
			out.write(data.getBytes());
			
			// using the flush() method
			out.flush();
			out.close();
		}
		
		catch (Exception e)
		{
			e.getStackTrace();
		}
	}
}