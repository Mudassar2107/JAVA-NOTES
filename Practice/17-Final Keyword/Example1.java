//Example of final variable
public class Example1
{
	final int speedlimit = 45;
	void run()
	{
		speedlimit = 55;
	}
	public static void main(String[] args)
	{
		Example1 e1 = new Example1();
		e1.run();
	}
}