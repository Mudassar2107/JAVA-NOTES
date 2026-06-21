class Bike
{
	int speed = 160;
}
class Honda extends Bike
{
	int speed = 200;
	
	public static void main(String[] args)
	{
		Bike b = new Bike();
		System.out.println(b.speed); // 160
	}
}