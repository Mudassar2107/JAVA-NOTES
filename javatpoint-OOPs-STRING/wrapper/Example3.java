// java program to convert all primitives into its corresponding
// wrapper objs and vice-versa
public class Example3
{
	public static void main(String[] args)
	{
		byte b1 = 10;
		short s = 20;
		int i = 30;
		long l = 40;
		float f = 50.0F;
		double d = 60.0D;
		char c = 'M';
		boolean b2 = true;
		
		// autoboxing converting primitives into objs
		Byte byteobj = b1;
		Short shortobj = s;
		Integer intobj = i;
		Long longobj = l;
		Float floatobj = f;
		Double doubleobj = d;
		Character charobj = c;
		Boolean booleanobj = b2;
		
		// printing objs
		System.out.println("---Printing object values---");
		System.out.println("byte object: "+byteobj);
		System.out.println("short object: "+shortobj);
		System.out.println("integer object: "+intobj);
		System.out.println("long object: "+longobj);
		System.out.println("float object: "+floatobj);
		System.out.println("double object: "+doubleobj);
		System.out.println("char object: "+charobj);
		System.out.println("boolean object: "+booleanobj);
		
		// unboxing converting objects to primitives
		byte bytevalue = byteobj;
		short shortvalue = shortobj;
		int intvalue = intobj;
		long longvalue = longobj;
		float floatvalue = floatobj;
		double doublevalue = doubleobj;
		char charvalue = charobj;
		boolean booleanvalue = booleanobj;
		
		// printing primitives
		System.out.println("---Printing primitive values---");
		System.out.println("byte value: "+bytevalue);
		System.out.println("short value: "+shortvalue);
		System.out.println("int value: "+intvalue);
		System.out.println("long value: "+longvalue);
		System.out.println("float value: "+floatvalue);
		System.out.println("double value: "+doublevalue);
		System.out.println("char value: "+charvalue);
		System.out.println("boolean value: "+booleanvalue);
	}
}