// java program to demonstrate OutputStream
import java.io.*;

public class O
{
	public static void main(String[] args) throws Exception
	{
		OutputStream os = new FileOutputStream("file.txt");
		byte b[] = {75,76,77,78,79,80};
		
		// illustrating write(byte[] b) method
		os.write(b);
		
		// illustrating flush() method
		os.flush();
		
		// illustrating write(int b) method
		for(int i=81; i<85; i++)
		{
			os.write(i);
		}
		os.flush();
		
		// close the stream
		os.close();
	}
}