//Case 2: Declare Exception
//B) If exception occurs
import java.io.IOException;
class M
{
	void method()throws IOException
	{
		throw new IOException("device error");
	}
}

public class Example4
{
	public static void main(String[] args)throws IOException
	{
		M m = new M();
		m.method();
		
		System.out.println("If exception occurs");
	}
}