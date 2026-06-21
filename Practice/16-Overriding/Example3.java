//Example of method overriding
class Bank
{
	int getRateOfInterest()
	{return 0;}
}
class SBI extends Bank
{
	int getRateOfInterest()
	{return 10;}
}
class ICICI extends Bank
{
	int getRateOfInterest()
	{return 12;}
}
class Axis extends Bank
{
	int getRateOfInterest()
	{return 14;}
}
public class Example3
{
	public static void main(String[] args)
	{
		SBI s = new SBI();
		ICICI ic = new ICICI();
		Axis a = new Axis();
		System.out.println("SBI Rate Of Interest: "+s.getRateOfInterest());
		System.out.println("ICICI Rate Of Interest: "+ic.getRateOfInterest());
		System.out.println("Axis Rate Of Interest: "+a.getRateOfInterest());
	}
}