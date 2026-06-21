//Difference between ArrayList and Vector
//Example of Java Vector
import java.util.*;
public class Example23
{
	public static void main(String[] args)
	{
		Vector<String> vec = new Vector<String>();
		
		vec.add("Nicco");
		vec.add("Eco");
		
		vec.addElement("Victoria");
		vec.addElement("Park Circus");
		vec.addElement("LohaPool");
		
		Enumeration enu = vec.elements();
		while(enu.hasMoreElements())
		{
			System.out.println(enu.nextElement());
		}
	}
}