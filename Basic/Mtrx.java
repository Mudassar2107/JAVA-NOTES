// Java Program to add two given Matrices.
public class Mtrx
{
	public static void main(String[] args)
	{
		int rows = 3;
		int columns = 3;
		// declaring the two matrices as 2d array
		int[][] A = {{2,8,6}, {5,1,-6}, {12,10,11}};
		int[][] B = {{5,6,8}, {9,7,2}, {13,15,17}};
		
		// declaring a matrix sum, that will be the sum of A
		// and B the sum matrix will have the same rows and columns
		// as the given matrices.
		
		int[][] sum = new int[rows][columns];
		for(int i=0; i<rows; i++)
		{
			for(int j=0; j<columns; j++)
			{
				sum[i][j] = A[i][j] + B[i][j];
			}
		}
		// displaying the sum matrix
		System.out.println("Sum of the given matrices is: ");
		for(int i=0; i<rows; i++)
		{
			for(int j=0; j<columns; j++)
			{
				System.out.println(sum[i][j] + " ");
			}
			System.out.println();
		}
	}
}