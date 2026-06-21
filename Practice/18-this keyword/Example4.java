//2) this: can be used to invoke current class method
class A1
{
	void m()
	{System.out.println("Hello m");}
	
	void n()
	{
		this.m();
		System.out.println("Hello n");
		//this.m();
	}
}
public class Example4
{
	public static void main(String[] args)
	{
		A1 a = new A1();
		a.n();
	}
}