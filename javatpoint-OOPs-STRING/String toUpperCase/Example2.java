//Java String toUpperCase(Locale locale) Method Example 2
import java.util.Locale;
public class Example2
{
	public static void main(String[] args)
	{
		String s1 = "mudassar sayeed";
		String turkish = s1.toUpperCase(Locale.forLanguageTag("tr"));
		String english = s1.toUpperCase(Locale.forLanguageTag("en"));
		
		System.out.println(turkish);
		System.out.println(english);
	}
}