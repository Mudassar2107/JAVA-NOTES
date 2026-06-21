import java.io.*;
public class FI
{
	public static void main(String[] args) throws IOException
	{
		int k;
		FileInputStream fis = new FileInputStream("./ms.txt");
		do
		{
			k=fis.read();
			if(k!=1)
			System.out.print((char)k);
		}
		while(k!=-1);
		fis.close();
	}
}