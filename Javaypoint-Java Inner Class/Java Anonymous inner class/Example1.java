//Java local inner class example
public class Example1
{
	//private int data = 65;
	int data=65;
	void display()
	{
		class Local
		{
			void print()
			{System.out.println(data);}
		}
		Local l = new Local();
		l.print();
	}
	
	public static void main(String[] args)
	{
		Example1 obj = new Example1();
		obj.display();
	}
}