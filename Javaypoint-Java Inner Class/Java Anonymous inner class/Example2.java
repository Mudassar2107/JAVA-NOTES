//Example of local inner class with local variable
public class Example2
{
	private int data = 98;
	
	void display()
	{
		int value = 6;
		class Local
		{
			void print()
			{
				System.out.println(value);
			}
		}	
			Local l = new Local();
			l.print();
	}	
		public static void main(String[] args)
		{
			Example2 obj = new Example2();
			obj.display();
		}
}