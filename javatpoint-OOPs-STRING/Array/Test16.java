class Test16
{
	public static void main(String[] args)
	{
		// initialize array
		int a[] = new int[] {1,2,3,4,5};
		// n determine the number of times an array should be rotated
		int n = 3;
		// displays original array
		System.out.println("Original array");
		for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i]+" ");
		}
		
		// rotate the given array by n times toward left
		for(int i=0;i<n;i++)
		{
			int j,first;
			// stores the first elements of the arrray
			first = a[0];
			for(j=0;j<a.length;j++)
			{
				// shift element of array by one
				a[i] = a[j+1];
			}
			// first element of array will be added to the end
			a[i] = first;
		}
		System.out.println();
		// displays resulting array after rotation
		System.out.println("Array after left rotation: ");
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i] +" ");
		}
	}
}