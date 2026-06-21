// java program to write data to file

import java.io.FileOutputStream;
import java.util.*;

public class F1
{
	public static void main(String[] args)
	{
		String data = "Welcome Mudassar";
		
		try
		{
			FileOutputStream output = new FileOutputStream("output.txt");
			
			// the getBytes() method used
			// convertes a string into bytes array.
			byte[] array = data.getBytes();
			
			// writing the string to the files by writing
			// each character one by one
			// writes byte to the file
			output.write(array);
			
			output.close();
		}
		
		catch (Exception e)
		{
			e.getStackTrace();
		}
	}
}