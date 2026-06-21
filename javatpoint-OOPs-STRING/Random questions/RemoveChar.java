//remove a particular character from a string
public class RemoveChar
{
	public static void main(String[] args)
	{
		String s = "My is name Mudassar.";
		System.out.println(charRemoveAt(s, 7));
	}
	
	public static String charRemoveAt(String s, int p)
	{
		return s.substring(0,p) + s.substring(p + 1);
	}
}