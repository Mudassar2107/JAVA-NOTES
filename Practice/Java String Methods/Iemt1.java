public class Iemt1
{
	public static void main(String[] args)
	{
		String s1 = null;
		String s2 = "beginnersbook";
		
		if(s1 == null || s1.isEmpty())
		{
			System.out.println("string s1 is empty or null");
		}
		else
		{
			System.out.println(s1);
		}
		if(s2 == null || s2.isEmpty())
		{
			System.out.println("string s2 is empty or null");
		}
		else
		{
			System.out.println(s2);
		}
	}
}