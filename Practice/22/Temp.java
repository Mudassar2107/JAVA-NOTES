// java program to illustrate constructor chaining
// within same class using this() keyword
class Temp
{
	// default constructor 1
	// default constructor will call another constructor
	// using this keyword from same class
    Temp()
    {
		// calls constructor 2
		this(8);
		System.out.println("The Default Constructor");
	}
	
	// parameterized constructor 2
	Temp(int x)
	{
		// calls constructor 3
		this(9, 45);
		System.out.println(x);
	}
	// parameterized constructor 3
	Temp(int x, int y)
	{
		System.out.println(x * y);
	}
	public static void main(String[] args)
	{
		 // invokes default constructor first
		 new Temp();
	}
}