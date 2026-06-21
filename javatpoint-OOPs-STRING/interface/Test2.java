interface Bank
{
	float RI();
}

class SBI implements Bank
{
	public float RI() {return 9.2f;}
}
class PNB implements Bank
{
	public float RI() {return 8.25f;}
}
class Test2
{
	public static void main(String[] args)
	{
		Bank b1 = new SBI();
		System.out.println("RateOfInterest:"+b1.RI());
		//b1.RI();
		Bank b2 = new PNB();
		System.out.println("RateOfInterest:"+b2.RI());
	}
}