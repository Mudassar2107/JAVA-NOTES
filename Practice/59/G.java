public class G
{
	public void x(String []s)
	{
		for (int i=0; i<s.length; i++)
			System.out.println(s[i]);
	}
	
	public void x(Integer []n)
	{
		for (int i=0; i<n.length; i++)
			System.out.println(n[i]);
	}
	
	public static void main(String []args)
	{
		G g = new G();
		Integer num[] = new Integer[] {55,32,01,58,65};
		String name[] = new String[] {"Mudassar", "Adnan", "Addy"};
		g.x(name);
		g.x(num);
	}
}