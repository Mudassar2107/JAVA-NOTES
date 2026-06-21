//1) By StringBuilder / StringBuffer
public class String1
{
	public static String reverseString(String str)
	{
		StringBuilder sb = new StringBuilder(str);
		sb.reverse();
		return sb.toString();
	}
}