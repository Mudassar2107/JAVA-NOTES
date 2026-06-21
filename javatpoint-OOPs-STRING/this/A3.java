class A3
{
	void m()
	{
		System.out.println(this); // print same reference id
	}
	public static void main(String[] args)
	{
		A3 a = new A3();
		System.out.println(a); // print the reference id
		a.m();
	}
}