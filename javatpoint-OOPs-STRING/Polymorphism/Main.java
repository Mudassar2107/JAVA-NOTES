class Bank
{
	float getROI() {return 0;}
}
class SBI extends Bank
{
	float getROI() {return 8.6f;}
}
class ICICI extends Bank
{
	float getROI() {return 7.5f;}
}
class AXIS extends Bank
{
	float getROI() {return 9.7f;}
}
class Main
{
	public static void main(String[] args)
	{
		Bank b;
		
		b = new SBI();
		System.out.println("SBI RI: "+b.getROI());
		
		b = new ICICI();
		System.out.println("ICICI RI: "+b.getROI());
		
		b = new AXIS();
		System.out.println("AXIS RI: "+b.getROI());
	}
}