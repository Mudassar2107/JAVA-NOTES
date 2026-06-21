//Java String compareTo(): ClassCastException

import java.util.*;

class Players
{
	private String name;
	
	//constructor
	public Players(String str)
	{
		name=str;
	}
}

public class Example4
{
	public static void main(String[] args)
	{
		Players ronaldo = new Players("Ronaldo");
		Players khabib = new Players("Khabib");
		Players pogba = new Players("Pogba");
		ArrayList<Players> al = new ArrayList<>();
		
		al.add(ronaldo);
		al.add(khabib);
		al.add(pogba);
		
		// performing binary search on the list al
		Collections.binarySearch(al, "Nadal",null);
	}
}