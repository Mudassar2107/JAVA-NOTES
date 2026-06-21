//Overriding
class Goat
{
	void eat()
	{
		System.out.println("Goat eating");
	}
}
class Cat
{
	void eat()
	{
		System.out.println("Cat eating");
	}
}
public class OverridingExample
{
	public static void main(String[] args)
	{
	   Cat e4 = new Cat();
	   e4.eat();
	   e4.eat();
	}   
}