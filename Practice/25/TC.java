// java program to demonstrate working of
// interface
import java.io.*;

// a simple interface
interface I
{
	// public, static and final
	final int a = 10;
	
	// public and abstract
	void display();
}
// a class that implements the interface.
class TC implements I 
{
	// implementing the capabilities of
	// interface.
	public void display()
	{
		System.out.println("Pawri");
	}
	// driver code
	public static void main(String[] args)
	{
		TC t = new TC();
		t.display();
		System.out.println(a);
	}
}