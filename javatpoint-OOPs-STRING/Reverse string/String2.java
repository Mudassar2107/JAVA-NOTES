public class String2
{
	public static String reversetring(String str)
	{
		char ch[] = str.toCharArray();
		String rev = "";
		for(int i=ch.length-1;i>=0;i--)
		{
			rev+=ch[i];
		}
		return rev;
	}
}