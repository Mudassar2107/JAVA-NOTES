// java program to illustrate constructor overloading
// using same task (addition operation) for different
// types of arguments.
import java.io.*;
class Geek2
{
	// constructor with one argument
	Geek2(String name)
	{
		System.out.println("constructor with one " +
		"argument - String : " + name);
	}
	
	// constructor with two argument
	Geek2(String name, int age)
	{
		System.out.println("constructor with two argument : " +
		" String and Integer : " + name + " "+ age);
	}
	
	// constructor with one argument but with different
	// type than previous...
	Geek2(long id)
	{
		System.out.println("constructor with one argument : " +
		"Long : " + id);
	}
}

class GFG2
{
	public static void main(String[] args)
	{
		// creating the objs of the class named 'Geek2'
		// by passing different arguments
		
		// invoke the constructor with one argument of
		//type 'String'
		Geek2 g2 = new Geek2("Muadassar Sayeed");
		
		// invoke the constructor with two arguments
		Geek2 g3 = new Geek2("Md Sayeed", 55);
		
		// invoke the constructor with one argument of
		// type 'long'
		Geek2 g4 = new Geek2(525252525);
	}
}


