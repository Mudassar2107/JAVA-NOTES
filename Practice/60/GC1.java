import java.util.*;
class GC1
{
	public static void main(String[] args)
	{
		ArrayList<String> l = new ArrayList<String>();
		l.add("hey");
		l.add("mudassar");
		
		String s = l.get(1);
		System.out.println(s);
		
		Iterator<String> itr = l.iterator();
		while(itr.hasNext())
		{ System.out.println(itr.next()) ;}
	}
}