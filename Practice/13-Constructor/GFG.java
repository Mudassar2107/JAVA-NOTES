// java program to illustrate calling a
// no-argument constructor
import java.io.*;
class Geek
{
	int num;
	String name;
	
	// this would be invoked while an obj
	// of that class is created
	Geek()
	{
		System.out.println("Be yourself; everyone else is already taken.");
	}
}
class GFG
{
	public static void main(String[] args)
	{
	
	// this would invoke default constructor.
	Geek g1 = new Geek();
	
	// default constructor provides the default
	// valued to the obj like 0, null
	System.out.println(g1.name);
	System.out.println(g1.num);
	}
}