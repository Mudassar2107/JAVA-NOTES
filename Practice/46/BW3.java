// java program explaining use of newline() method

import java.io.*;

public class BW3
{
	public static void main(String[] args)
	{
		// initializing FileWriter
		FileWriter fw;
		try
		{
			fw = new FileWriter("ABC2.txt");
			
			// initialing BufferedWriter
			BufferedWriter bw = new BufferedWriter(fw);
			System.out.println("Buffered Writer start writing :)");
			
			// use of write() method to write the value in 'ABC' file
			// printing "mudassar"
			bw.write("MUDASSAR");
			
			// for next line
			bw.newLine();
			
			// printing 'good'
			bw.write("IS GOOD");
			
			// for next line
			bw.newLine();
			
			// printing 'boy'
			bw.write("BOY");
			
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