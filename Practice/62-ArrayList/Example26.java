//How to Compare Two ArrayList in Java
//Java removeAll() method (finding the missing element) Example-2
import java.util.*;
public class Example26
{
	public static void main(String[] args)
	{
		System.out.println("First list: ");
		ArrayList<String> firstList = new ArrayList<String>();
		firstList.add("Ahmed");
		firstList.add("Aman");
		firstList.add("Azlan");
		firstList.add("Intekhab");
		firstList.add("Rohan");
		System.out.println(firstList);
		
		System.out.println("Second list: ");
		ArrayList<String> secondList = new ArrayList<String>();
		secondList.add("Ahmed");
		secondList.add("Aman");
		secondList.add("Wahid");
		secondList.add("Intekhab");
		secondList.add("Rohan");
		System.out.println(secondList);
		
		secondList.removeAll(firstList);
		System.out.println("Un-common element second list");
		System.out.println(secondList);
	}
}
