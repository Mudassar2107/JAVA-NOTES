//Q) Is final method inherited?
//Ans) Yes, final method is inherited but you cannot override it. For Example:

class Bike
{
	final void run() {System.out.println("running..");}
}
class Honda extends Bike
{
	public static void main(String[] args)
	{
		new Honda().run();
	}
}