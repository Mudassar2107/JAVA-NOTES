class Animal
{
	void eat()
	{System.out.println("eating...");}
}
class Dog extends Animal
{
	void bark()
	{System.out.println("barking.....");}
}
class Cat extends Animal
{
	void meow()
	{System.out.println("meowing...");}
}
class TestHH
{
	public static void main(String[] args)
	{
		Cat c = new Cat();
		//Animal a = new Cat();
		c.eat();
		//a.bark();
		c.meow();
	}
}