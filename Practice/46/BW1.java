// java program illustrating use of write(int x) method

import java.io.*;
public class BW1
{
	public static void main(String[] args)
	{
		// initializing FileWriter
		FileWriter a_file;
		try
		{
			a_file = new FileWriter("ABC.txt");
			
			// initialing BufferedWriter
			BufferedWriter bf = new BufferedWriter(a_file);
			System.out.println("Buffered writer start writing :)");
			
			// use of write() method to write the value in 'ABC' file
			// printing E
			bf.write(69);
			
			// printing 1
			bf.write(49);
			
			// closing BufferedWriter to end operation
			bf.close();
			System.out.println("Written successfully");
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}
}