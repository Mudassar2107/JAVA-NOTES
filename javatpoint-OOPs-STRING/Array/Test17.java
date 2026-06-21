public class Test17
{
	public static void main(String[] args)
	{
		// initialize array
		int a[] = new int[] {1,2,3,4,2,7,8,8,3};
		System.out.println("Duplicate elements in given array: ");
		// searches for duplicate element
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]==a[j])
					System.out.println(a[j]);
			}
		}	
	}
}