//Java Program to reverse tOGGLE each word in String
public class Toggle2
{
	public static String reverseToggle(String str)
	{
		String words[] = str.split("\\s");;
		String reverseToggle = "";
		for(String w:words)
		{
			StringBuilder sb = new StringBuilder(w);
			sb.reverse();
			String first = w.substring(0,1);
			String afterfirst = w.substring(1);
			reverseToggle+=first.toLowerCase()+afterfirst.toUpperCase()+" ";
		}
		return reverseToggle.trim();
	}
}