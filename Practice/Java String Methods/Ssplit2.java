public class Ssplit2
{
	public static void main(String[] args)
	{
		String x = ",ab;gh;bc;pq#kk$bb";
		String[] s = x.split("[,;#$]");
		
		// total how many substring? the array length
		System.out.println("no. of substrings: "+s.length);
		
		for(int i=0; i < s.length; i++)
		{
			System.out.println("Str["+i+"]:"+s[i]);
		}
	}
}