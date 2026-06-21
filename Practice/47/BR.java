import java.io.*;
public class BR
{
	public static void main(String[] args) throws IOException
	{
		int x;
		BufferedReader br = new BufferedReader(new FileReader("file.txt"));
		while ((x=br.read())!=-1)
		{
			System.out.print((char)x);
		}
		br.close();
	}
}