//Returning a Class or Interface
class Sumeg
{
	private int m;
	
	public Sumeg(int s)
	{
		m = s;
	}
	public Sumeg addition()
	{
		Sumeg output = new Sumeg(m + 2000);
		return output;
	}
	public void display()
	{
		System.out.println("Addition: "+m);
	}
}
public class Example6
{
	public static void main(String[] args)
	{
		Sumeg e6 = new Sumeg(213);
		Sumeg e2;
		e2 = e6.addition();
		e2.display();
	}
}