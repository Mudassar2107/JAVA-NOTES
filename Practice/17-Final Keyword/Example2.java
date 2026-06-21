//2) Java final method
class Bike
{
	final void run()
	{
		System.out.println("Bike is running");
	}
}
class Pulsar extends Bike
{
	void run()
	{
		System.out.println("Pulsar is brand of bike");
	}
}
public class Example2
{
	public static void main(String[] args)
	{
		Pulsar e2 = new Pulsar();
		e2.run();
	}
}