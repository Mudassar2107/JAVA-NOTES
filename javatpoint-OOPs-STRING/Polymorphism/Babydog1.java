class Animal
{
	void eat() {System.out.println("animal is eating..");}
}
class Dog extends Animal
{
	void eat() {System.out.println("dog is eating..");}
}
class Babydog1 extends Animal
{
	//void eat() {System.out.println("babydog is eating..");}
	
	public static void main(String[] args)
	{
		Animal a;
		a = new Babydog1();
		a.eat();
		/*Animal a1,a2;
		a1 = new Animal();
		a2 = new Dog();
		a1.eat();
		a2.eat();*/
	}
}