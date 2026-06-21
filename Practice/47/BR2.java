import java.io.*;
public class BR2
{
	public static void main(String[] args) throws IOException
	{
		BufferedReader br = new BufferedReader(new FileReader("file.txt"));
		char[] s = new char[182];
		br.read(s,0,175);
		System.out.println(s);
		br.close();
	}
}