class B
{
	A2 obj;
	B(A2 obj)
	{
		this.obj=obj;
	}
	void display()
	{
		System.out.println(obj.data); // using data member of A2 class
	}
}
class A2
{
	int data = 10000;
	A2()
	{
		B b = new B(this);
		b.display();
	}
	public static void main(String[] args)
	{
		A2 a = new A2();
	}
}