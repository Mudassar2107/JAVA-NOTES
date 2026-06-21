class Greeting
{
	public void sayG()
	{
		System.out.println("Heya");
	}
}

class I
{
	
	Greeting g = new Greeting()
	{
	public void sayG()
	{
		System.out.println("Heya There!");
	}
	};
}

public class A
{
	public static void main(String[] args)
	{
		I i = new I();
		i.g.sayG();
	}
}