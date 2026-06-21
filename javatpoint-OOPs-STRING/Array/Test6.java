// java program to demonstrate the case of 
// ArrayIndexOutOfBoundsException in a java array.
public class Test6
{
	public static void main(String[] args)
	{
		int a[] = {65,58,30,40,90};
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]);
		}
	}
}