// java program explaining use of flush() and close() method

import java.io.*;

public class BW4
{
	public static void main(String[] args)
	{
		// initializing FileWriter
		FileWriter fw;
		try
		{
			fw = new FileWriter("ABC3.txt");
			
			// initialing BufferedWriter
			BufferedWriter bw = new BufferedWriter(fw);
			System.out.println("Buffered Writer start writing :)");
			
			// use of write() method to write value in 'abc3' file
			
			bw.write(69); // printing EC
			bw.newLine();
			bw.write(49); // printing ICC_ColorSpace
			// flush() method : flushing the stream
			bw.flush();
			
			// cosing BufferedWriter to end operation
			bw.close();
			System.out.println("Written successfully");
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}
}