//Program to find the frequency of each element in the array.
public class Test15
{
	public static void main(String[] args)
	{
		// initialize array
		int a[] = new int[] {1,2,8,3,2,2,2,5,1};
		// array fr will store frequencies of element
		int fr[] = new int[a.length];
		int visited = -1;
		for(int i=0;i<a.length;i++)
		{
			int count = 1;
			for(int j=0;j<a.length;j++)
			{
				if(a[i]==a[j])
				{
					count++;
					// to avoid counting same element again
					fr[j] = visited;
				}
			}
			if(fr[i] != visited)
				fr[i] = count;
		}
		
		// displaying the frequency of each element present in array
		System.out.println("---------------------------------------");
		System.out.println("Element | Frequency");
		System.out.println("---------------------------------------");
		for(int i=0;i<fr.length;i++)
		{
			if(fr[i] != visited)
				System.out.println("  " +a[i] +"  |  " +fr[i]);
		}
		System.out.println("----------------------------------------");
	}
}