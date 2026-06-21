import java.io.*;
class H
{
	void method() throws IOException
	{
		System.out.println("Device operation performed");
	}
}

class T4
{
	public static void main(String[] args) throws IOException
	{
		H h = new H();
		h.method();
		
		System.out.println("System is going well...");
	}
}