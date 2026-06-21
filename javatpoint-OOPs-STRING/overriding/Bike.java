class Vehicle
{
	void run(){System.out.println("Bike is a vehicle");}
}
class Bike extends Vehicle
{
	void run(){System.out.println("Bike is running safely");}
	
	public static void main(String[] args)
	{
		Bike b1 = new Bike();
		b1.run();
	}
}