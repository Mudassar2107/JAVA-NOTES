// java program to clone the array
class Test11
{
	public static void main(String[] args)
	{
		int arr[] = {55,65,23,89};
		System.out.println("Printing original array:");
		for(int i:arr)
			System.out.println(i);
		
		System.out.println("Printing clone of the array");
		int carr[] = arr.clone();
		for(int i:carr)
			System.out.println(i);
		
		System.out.println("Are both equal?");
		System.out.println(arr==carr);
	}
}