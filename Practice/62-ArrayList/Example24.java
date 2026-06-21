//How to Compare Two ArrayList in Java
//Java equals() method
import java.util.*;
public class Example24
{
	public static void main(String[] args)
	{
		ArrayList<String> firstList = new ArrayList<String>();
		firstList.add("Door");
		firstList.add("Wall");
		firstList.add("Bulb");
		firstList.add("Fan");
		System.out.println(firstList);
		
		ArrayList<String> secondList = new ArrayList<String>();
		secondList.add("Door");
		secondList.add("Wall");
		secondList.add("Bulb");
		secondList.add("Fan");
		System.out.println(secondList);
		
		boolean value1 = firstList.equals(secondList);
		System.out.println("Output: "+value1);
		
		secondList.add("Apple");
		
		boolean value2 = firstList.equals(secondList);
		System.out.println(value2);
	}
}