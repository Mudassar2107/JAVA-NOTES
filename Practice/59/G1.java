public class G1
{
	public <M> void x(M []s)
	{
		for (M y:s)
			System.out.println(y);
	}
	 
	public static void main(String []args)
	{
		G1 g = new G1 ();
		Integer num[] = new Integer[] {55,32,01,58,65};
		String name[] = new String[] {"Mudassar", "Adnan", "Addy"};
		g.x(name);
		g.x(num);
	}
}