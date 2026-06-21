//If the superclass method does not declare an exception
import java.io.*;
class Parent
{
	void msg()
	{
		System.out.println("parent method");
	}
}

public class Example1 extends Parent
{
	//overriding the method in child class  
    //gives compile time error
	void msg()throws IOException
	{
		System.out.println("TestExceptionChild");
	}
	
	public static void main(String[] args)
	{
		Parent p = new Parent();
		p.msg();
	}
}