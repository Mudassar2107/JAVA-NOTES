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
class BabyDog extends Animal
{
	void weep()
	{System.out.println("weeping...");}
}
class TestMH
{
	public static void main(String[] args)
	{
		BabyDog b = new BabyDog();
		d.eat();
		d.bark();
		d.weep();
	}
}