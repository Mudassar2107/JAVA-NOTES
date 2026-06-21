class Animal
{
	void eat(){System.out.println("eating....");}
}
class Dog extends Animal
{
	void bark(){System.out.println("brking....");}
	
	void printFn()
	{
		super.eat();
		bark();
	}
}
class Testsuper2
{
	public static void main(String[] args)
	{
		Dog d = new Dog();
		d.printFn();
	}
}