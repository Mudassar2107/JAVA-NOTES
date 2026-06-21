// java program to illustrate error while
// using class from different package with
// default modifier
package p2;
import p1.*;

// this class is having default access modifier
class GeekN
{
	public static void main(String[] args)
	{
		// accessing class Geek from package p1
		Geeks obj = new Geek();
		
		obj.display();
	}
}