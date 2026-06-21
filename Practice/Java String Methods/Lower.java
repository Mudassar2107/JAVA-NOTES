import java.util.Locale;
class Lower
{
	public static void main(String[] args)
	{
		String s = "ABC IS NOT EQUAL TO XYZ";
		// stamdard method of conversion
		System.out.println(s.toLowerCase());
		
		// by specifying locale
		System.out.println(s.toLowerCase(Locale.FRANCE));
	}
}