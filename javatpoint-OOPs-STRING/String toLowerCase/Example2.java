//Java String toLowerCase(Locale locale) Method Example 2
import java.util.Locale;
public class Example2
{
	public static void main(String[] args)
	{
		String s = "JAVATPOINT HELLO CROTNA";
		String eng = s.toLowerCase(Locale.ENGLISH);
		System.out.println(eng);
		String turkish = s.toLowerCase(Locale.forLanguageTag("tr"));
		System.out.println(turkish);
	}
}