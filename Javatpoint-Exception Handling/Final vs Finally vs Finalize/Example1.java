//Java final Example
public class Example1
{
	final int age = 21;
	void display()
	{
		//reassigning value to age variable   
        // gives compile time error  
		age = 32;
	}
	
	public static void main(String[] args)
	{
		Example1 obj = new Example1();
		obj.display();
	}
}