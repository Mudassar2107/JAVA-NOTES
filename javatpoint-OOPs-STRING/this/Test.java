class A
{
	A getA()
	{
		return this;
	}
	void msg()
	{
		System.out.println("Hello JVM");
	}
}	
	class Test
	{
		public static void main(String[] args)
		{
			new A().getA().msg();
		}
	}
