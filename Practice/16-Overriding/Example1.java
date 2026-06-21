//Understanding the problem without method overriding
class Vehicle
{
	public void run()
	{
		System.out.println("Vehicle running");
	}
}
class Bike extends Vehicle
{
	/*public void run()
	{}*/
}
public class Example1
{
	public static void main(String[] args)
	{
		Bike e1 = new Bike();
		e1.run();
	}
}