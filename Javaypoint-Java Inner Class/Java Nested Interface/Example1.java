//Example of nested interface which is declared within the interface
interface Showable
{
	void show();
	interface Message
	{
		void printMsg();
	}
}

class Example1 implements Showable.Message
{
	public void printMsg()
	{
		System.out.println("Hello Java nested interface example");
	}
	
	public static void main(String[] args)
	{
		Showable.Message obj = new Example1();
		obj.printMsg();
	}
}