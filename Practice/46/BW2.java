// java program illustrating use of write(String args, int offset, int length) method
import java.io.*;
public class BW2
{
	public static void main(String[] args)
	{
		// initializing a FileWriter
		FileWriter fw;
		try
		{
			fw = new FileWriter("ABC1.txt");
			
			// initializing a BufferedWriter
			BufferedWriter bw = new BufferedWriter(fw);
			System.out.println("Buffered Writer start writing :)");
			String arg = "Hello Mudassar";
			int offset = 6;
			bw.write(arg,offset,arg.length()-offset);
			
			// closing buffer
			bw.close();
			System.out.println("Written successfully");
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}
}