// java program to demonstrate
// cloning of one-dimensional arrays

class A9
{
	public static void main(String[] args)
	{
		int intA[] = {4,5,6,4};
		
		int cloneA[] = intA.clone();
		
		// will print false as deep copy is created
		// for one-dimensional array
		System.out.println(intA == cloneA);
		
		for (int i = 0; i < cloneA.length; i++)
		{
			System.out.println(cloneA[i]+" ");
		}
	}
}