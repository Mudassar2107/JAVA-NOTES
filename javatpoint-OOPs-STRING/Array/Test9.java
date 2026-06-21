// java program to get the class name of array in java
class Test9
{
	public static void main(String[] args)
	{
		// declaration and initialization od array
		int a[] = {5,6,9};
		// getting the class name of java array
		Class c = a.getClass();
		String name = c.getName();
		// printing the class name of java array
		System.out.println(name);
	}
}