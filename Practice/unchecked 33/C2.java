import java.io.*;
public class C2
{
	public static void main(String[] args) throws IOException
	{
		FileInputStream fis = null;
		// this constructor FileInputStream(File filename)
		// throws FileNotFoundException which is a checked exception
		 fis = new FileInputStream("B:/myfile.txt");
		 int k;
		 
		 // method read() of FileInputStream class also throws
		 // a checked exception: IOException
		 
		 while ((k = fis.read()) != -1)
		 {
			 System.out.println((char)k);
		 }
		 // this method close() closes the file input stream
		 // it throws IOException
		 fis.close();
	}
}