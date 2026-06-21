//How to Compare Two ArrayList in Java
//Java removeAll() method (finding the missing element)Example-1
import java.util.*;
public class Example25
{
	public static void main(String[] args)
	{
		ArrayList<Integer> firstList = new ArrayList<Integer>();
		firstList.add(52);
		firstList.add(65);
		firstList.add(98);
		firstList.add(102);
		
		ArrayList<Integer> secondList = new ArrayList<Integer>();
		secondList.add(52);
		secondList.add(65);
		secondList.add(90);
		secondList.add(102);
		
		secondList.removeAll(firstList);
		System.out.println(secondList);
	}
}