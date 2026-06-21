//Que) Can we initialize blank final variable?
//Yes, but only in constructor. For example:

class Bike1
{
	final int speed; // blank final variable
	
	Bike1()
	{
		speed = 150;
		System.out.println(speed);
	}
	
	public static void main(String[] args)
	{
		new Bike1();
	}
}