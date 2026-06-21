// java program to illustrate error while
// using class from different package with
// private modifier
package p3;

class A
{
	private void display()
	{
		System.out.println("n some ways, programming is like painting.");
		
	}
}
class B 
{
	public static void main(String[] args)
	{
		A obj = new A();
		// trying to access private method
		// of another class
		obj.display();
	}
}