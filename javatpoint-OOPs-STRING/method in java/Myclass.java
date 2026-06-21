abstract class Demo // abstract class
{
	// abstract method declaration
	abstract void display();
}
public class Myclass extends Demo
{
	// method implementation
	void display()
	{
		System.out.println("Abstract method");
	}
	public static void main(String[] args)
	{
		// creating obj of abstract class
		Demo obj  = new Myclass();
		// invoking abstract method
		obj.display();
	}
}