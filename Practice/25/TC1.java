import java.io.*;

	interface Vehicle
{
	// all are the abstract methods.
	void changeGear(int a);
	void speedUp(int a);
	void applyBrakes(int a);
}

class Bicycle implements Vehicle
{
	int speed;
	int gear;
	
	// to change gear
	@Override
	public void changeGear(int newGear)
	{
		gear = newGear;
	}
	
	// to increase speed
	@Override
	public void speedUp(int increment)
	{
		speed = speed + increment;
	}
	
	// to decrease speed
	@Override
	public void applyBrakes(int decrement)
	{
		speed = speed - decrement;
	}
	public void printStates()
	{
		System.out.println("speed: " + speed
		+ " gear: " + gear);
	}	
}

class Bike implements Vehicle
{
	int speed;
	int gear;
	
	// to change gear
	@Override
	public void changeGear(int newGear)
	{
		gear = newGear;
	}
	
	// to increase speed
	@Override
	public void speedUp(int increment)
	{
		speed = speed + increment;
	}
	
	// to decrease speed
	@Override
	public void applyBrakes(int decrement)
	{
		speed = speed - decrement;
	}
	public void printStates()
	{
		System.out.println("speed: " + speed
		+ " gear: " + gear);
	}	
}
class TC1
{
	public static void main(String[] args)
	{
	 // creating an interface of bicycle
	 // doing some operations
	 Bicycle b = new Bicycle();
	 b.changeGear(2);
	 b.speedUp(3);
	 b.applyBrakes(1);
	 System.out.println("Bicycle present state :");
	 b.printStates();
	 
	 // creating instance of the bike.
	 Bike bi = new Bike();
	 bi.changeGear(1);
	 bi.speedUp(4);
	 bi.applyBrakes(3);
	 
	 System.out.println("Bike present state :");
	 bi.printStates();
	}
}
