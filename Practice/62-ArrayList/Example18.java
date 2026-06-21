//Difference between Array and ArrayList
//Example of Array
public class Example18
{
	public static void main(String[] args)
	{
		int array[] = new int[4];
		
		array[0] = 98;
		array[1] = 105;
		array[2] = 55;
		array[3] = 32;
		
		/*
		for(int i=0; i<array.length; i++)
		{
			System.out.print(array[i]+" ");
		}
		*/
		for(Integer Arr:array)
		{
			System.out.print(Arr+" ");
		}
	}
}