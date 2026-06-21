//Performance Test of StringBuffer and StringBuilder
public class Test3
{
	public static void main(String[] args)
	{
		long startTime = System.currentTimeMillis();
		StringBuffer sb1 = new StringBuffer("Java");
		for(int i=0;i<10000;i++)
		{
			sb1.append("Tpoint");
		}
		System.out.println("Time taken by StringBuffer: "+ (System.currentTimeMillis()-startTime) + "ms");
		
		startTime = System.currentTimeMillis();
		StringBuilder sb2 = new StringBuilder("Java");
		for(int i=0;i<10000;i++)
		{
			sb2.append("Tpoint");
			System.out.println("Time taken by StringBuilder: "+ (System.currentTimeMillis()-startTime) + "ms");
		
		}
		
	}
}