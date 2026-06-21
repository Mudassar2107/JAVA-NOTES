// superclass
class Base 
{
	int x;
	Base(int z)
	{
		x=z;
	}
}
// subclass
class Derived extends Base
{
	int y;
	Derived(int z, int i)
	{
		super(z);
		y=i;
	}
	void display()
	{
		System.out.println("x = "+x+", y = "+y);
	}
}
public class Main 
{
	public static void main(String[] args)
	{
		Derived d = new Derived(20, 40);
		d.display();
	}
}