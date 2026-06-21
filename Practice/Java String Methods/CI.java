public class CI
{
	public static void main(String[] args)
	{
		String s1 = "HELLO";
		String s2 = "hello";
		String s3 = "HeLLO";
		
		int v1 = s1.compareToIgnoreCase(s2);
		System.out.println("s1 and s2 comparison: "+v1);
		
		int v2 = s1.compareToIgnoreCase(s3);
		System.out.println("s1 and s3 comparison: "+v2);
		
		int v3 = s1.compareToIgnoreCase("HeLLo");
		System.out.println("s1 abd HeLLo comparison: "+v3);
	}
}