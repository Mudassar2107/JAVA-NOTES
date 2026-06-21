class A
{
	void m()
	{
		System.out.println("hello adnan");
	}
	void n()
	{
		System.out.println("hello mudassar");
		m();
		//this.m();
	}
}
class TestThis2
{
	public static void main(String[] args)
	{
		new A().n();
		//A a = new A();
		//a.n();
	}
}