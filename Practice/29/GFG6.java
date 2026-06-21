// java program to demonstrate
// cloning of multi-dimensional arrays

class GFG6
{
	public static void main(String[] args)
	{
		int intA[][] = {{1,2,3},{7,8}};
		
		int cloneA[][] = intA.clone();
		
		// will print false 
		System.out.println(intA == cloneA);
		
		// will print true as shallow copy is created
		// i.e. sub-array are shared
		System.out.println(intA[0] == cloneA[0]);
		System.out.println(intA[1] == cloneA[1]);
	}
}