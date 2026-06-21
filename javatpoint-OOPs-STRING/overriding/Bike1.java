class Vehicle
{
	void run(){System.out.println("Bike is a vehicle");}
}
class Bike1 extends Vehicle
{
void run(){System.out.println("Bike is running safely");}

void printValue()
{
	super.run();
	run();
}

public static void main(String[] args)
{
	Bike1 b = new Bike1();
	b.printValue();
}
}