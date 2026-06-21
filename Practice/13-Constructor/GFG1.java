// java program to illustrate calling of
// parameterized constructor
import java.io.*;
class Geek1
{
	
	// data members of the class.
	String name;
	int id;
	 // constructor would initialize data members
	 // with the values of passed arguments while
	 // object of that class created.
	 Geek1(String name, int id)
	 {
		 this.name = name;
		 this.id = id;
	 }
}
class GFG1
{
	public static void main(String[] args)
	{
		// this would invoke the parameterized constructor.
		Geek1 g1 = new Geek1("Mudassar Sayeed", 1);
		System.out.println("GeekName :" + g1.name +
		" and GeekId : " + g1.id);
	}
}