// an example to show that interface can
// have methods fro  JDK 1.8 onwards
interface I1
{
	final int a = 10;
	default void display()
	{
		System.out.println("Hello");
	}
}

// a class that implements the interface.
class TC2 implements I1
{
	// driver code
	public static void main(String []args)
	{
		TC2 t = new TC2();
		t.display();
	}
}