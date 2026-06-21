import java.io.*;
public class BW
{
	public static void main(String[] agrs) throws IOException
	{
		FileWriter fw = new FileWriter("file.txt",true);
		BufferedWriter bf = new BufferedWriter(fw);
		bf.write("Bench press and deadlift");
		bf.close();
	}
}