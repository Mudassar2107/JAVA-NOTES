// java program to illustrate the use of multidimensional array
class Test7
{
	public static void main(String[] args)
	{
		// declaring and initializing 2D array
		int a[][] = {{5,8,3},{9,20,6},{15,12,25}};
		// printing 2D array
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}	
	}
}