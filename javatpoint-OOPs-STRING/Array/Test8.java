// java program to illustrate the jagged array
class Test8
{
	public static void main(String[] args)
	{
		// declaring a 2D array with odd columns
		int a[][] = new int[3][];
		a[0] = new int[3];
		a[1] = new int[5];
		a[2] = new int[6];
		
		// initializing a jagged array
		int count = 0;
		for(int i=0;i<a.length;i++)
		for(int j=0;j<a.length;j++)
			a[i][j]	= count++;
		
		// printing the data of a jagged array
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a.length;j++)
			{
				System.out.print(a[i][j]+" ");
			}
			System.out.println(); // new libe
		}
	}
}