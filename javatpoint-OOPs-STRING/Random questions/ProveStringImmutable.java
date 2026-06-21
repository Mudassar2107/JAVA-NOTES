//Write a code to prove that strings are immutable in java
public class ProveStringImmutable
{
	public static void referenceCheck(Object x, Object y)
	{
		if(x == y)
		{
			System.out.println("Both poiting to te same reference");
			
		}
		else
		{
			System.out.println("Both are poiting to different reference");
		}
	}
	
	public static void main(String[] args)
	{
		String s1 = "Java";
		String s2 = "Java";
		System.out.println("Before Modification in s1");
		referenceCheck(s1, s2);
		s1 += "ava";
		System.out.println("After Modification");
		referenceCheck(s1, s2);
	}
}