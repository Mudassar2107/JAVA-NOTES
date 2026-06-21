import java.io.*;
public class F
{
	public static void main(String[] agrs) throws IOException
	{
		File f1 = new File("C:/Users/faizy/Desktop/Java/Practice/43/name1.txt");
		f1.createNewFile();
		System.out.println("Is exist:"+f1.exists());
		System.out.println("File size:"+f1.length());
		f1.delete();
	}
}