abstract class Person
{
	abstract void eat();
}
class A1
{
	public static void main(String[] args)
	{
		Person p = new Person()
		{
			void eat()
			{System.out.println("Waterlemon");}
		};
		p.eat();
	}
}