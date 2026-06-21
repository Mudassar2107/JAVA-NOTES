// Example of static variable
public class Sttc
{
	public static String S = "We Made It, It’s Friday!";
	
	public static void main(String[] args)
	{
		Sttc o1 = new Sttc();
		Sttc o2 = new Sttc();
		Sttc o3 = new Sttc();
		
		// all three will display "We Made It, It’s Friday!"
		System.out.println(o1.S);
		System.out.println(o2.S);
		System.out.println(o3.S);
		
		// changing the caption "Missing some true hearts around."
		o2.S = "Missing some true hearts around.";
		
		// all three will display Missing some true hearts around.
		System.out.println(o1.S);
		System.out.println(o2.S);
		System.out.println(o3.S);
	}
}