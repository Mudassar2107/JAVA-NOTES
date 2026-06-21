public class Example4
{
	static int n1=0,n2=1,n3=2;
	static void printFibo(int count)
	{
		if(count>0)
		{
			n3 = n1+n2;
			n1=n2;
			n2=n3;
			System.out.println(" "+n3);
			printFibo(count-1);
		}
	}
	
	public static void main(String[] args)
	{
		int count = 15;
		System.out.print(n1+" "+n2); // printing 0 and 1
		printFibo(count-2); // n-2 becz 2 nos. are already printed
	}	
}