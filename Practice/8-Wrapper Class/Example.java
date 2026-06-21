public class Example
{
	public static void main(String[] args)
	{
		int i = 30;
	    long l =40;
	    float f = 40.0F;
	    double d = 70.0D;
	    char c = 'm';
		
		//converting primitive into objects
		Integer intobj = i;
		Long longobj = l;
		Float floatobj = f;
		Double doubleobj = d;
		Character charobj = c;
		
		System.out.println(intobj);
		System.out.println(longobj);
		System.out.println(floatobj);
		System.out.println(doubleobj);
		System.out.println(charobj);
		
		// converting objects into primitive
		int intvalue = intobj;
		long longvalue = longobj;
		float floatvalue = floatobj;
		double doublevalue = doubleobj;
		char charvalue = charobj;
		
		System.out.println(intvalue);
		System.out.println(longvalue);
		System.out.println(floatvalue);
		System.out.println(doublevalue);
		System.out.println(charvalue);
	}
}