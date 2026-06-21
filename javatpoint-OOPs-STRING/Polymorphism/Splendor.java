class Bike
{
	void run() {System.out.println("running..");}
}
class Splendor extends Bike
{
	void run() {System.out.println("running safely with 60kn");}
	
	public static void main(String[] args)
	{
		Bike b = new Splendor(); //upcasting
		b.run();
	}
}