//Case 2: Declare Exception
//A) If exception does not occur
import java.io.IOException;
class M
{
	void method()throws IOException
	{
		System.out.println("device operation performed");
	}
}

public class Example3
{
	public static void main(String[] args)throws IOException
	{
		M m = new M();
		m.method();
		
		System.out.println("Declare Exception");
		System.out.println("If exception does not occur");
	}
}