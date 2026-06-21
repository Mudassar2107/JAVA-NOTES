// java program to demonstrate
// class objs for array
// important

class A8
{
	public static void main(String[] args)
	{
		int intA[] = new int[4];
		byte byteA[] = new byte[4];
		short shortA[] = new short[4];
		
		// array of Strings
		String[] strA = new String[4];
		
		System.out.println(intA.getClass());
		System.out.println(intA.getClass().getSuperclass());
		System.out.println(byteA.getClass());
		System.out.println(shortA.getClass());
		System.out.println(strA.getClass());
	}
}