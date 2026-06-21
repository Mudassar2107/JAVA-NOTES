interface printable
{
	void print();
}

class A implements printable
{
	public void print() {System.out.println("Heya I'm Mudassar");}
	
	public static void main(String[] args)
	{
		A obj = new A();
		obj.print();
	}
}