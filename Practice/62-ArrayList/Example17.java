//How to Compare Two ArrayList in Java
//Java equals() method
//Java removeAll() method (finding the missing element)
import java.util.*;
public class Example17
{
	public static void main(String[] args)
	{
		ArrayList firstList = new ArrayList();
		firstList.add("Apple");
		firstList.add("Grapes");
		firstList.add("Mango");
		firstList.add("Pears");
		System.out.println(firstList);
		
		ArrayList secondList = new ArrayList();
		secondList.add("Apple");
		secondList.add("Grapes");
		secondList.add("Mango");
		secondList.add("Pears");
		secondList.add("Papaya");
		System.out.println(secondList);
		
		/*boolean firstVal = firstList.equals(secondList);
		System.out.println(firstVal);
		
		secondList.add("Papaya");
		boolean secondVal = firstList.equals(secondList);
		System.out.println(secondVal);*/
		
		//Remove
		secondList.removeAll(firstList);
		System.out.println(secondList);
	}
}