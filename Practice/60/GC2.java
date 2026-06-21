import java.util.*;
class GC2
{
	public static void main(String[] args)
	{
		Map<Integer,String> map = new HashMap<Integer,String>();
		map.put(1,"mudassar");
		map.put(5,"adnan");
		map.put(3,"rehan");
		map.put(2,"zayan");
		map.put(7,"hena");
		map.put(6,"neha");
		
		// now use Map.Entry for set and iterator
		Set<Map.Entry<Integer,String>> set = map.entrySet();
		
		Iterator<Map.Entry<Integer,String>> itr = set.iterator();
		while(itr.hasNext())
		{
			Map.Entry e = itr.next();
			System.out.println(e.getKey()+ " "+e.getValue());
		}
	}
}