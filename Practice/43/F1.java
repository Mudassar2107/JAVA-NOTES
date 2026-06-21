// in this program, we accepts a file or directory name from
// command line arguments. then the program will check if
// that file or directory physically exist or not and
// is displays the property of that file or directory.
import java.io.*;

// displaying file property
class F1
{
	public static void main(String[] agrs) throws IOException
	{
		// accept file name or directory name through command line args
		String fname = agrs[0];
		
		//pass the filename or directory name to file obj
		File f = new File(fname);
		
		// apply file class methods on file obj
		System.out.println("File name:"+f.getName());
		System.out.println("Path:"+f.getPath());
		System.out.println("Absolute path:"+f.getAbsolutePath());
		System.out.println("Parent:"+f.getParent());
		System.out.println("Exists:"+f.exists());
		if(f.exists())
		{
			System.out.println("Is writeable:"+f.canWrite());
			System.out.println("Is readable"+f.canRead());
			System.out.println("Is a directory:"+f.isDirectory());
			System.out.println("File size in bytes"+f.length());
		}
	}
}