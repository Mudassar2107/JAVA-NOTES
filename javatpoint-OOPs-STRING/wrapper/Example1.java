// java program to convert primitive into objs
// autoboxing exampleof int to integer
public class Example1
{
	public static void main(String[] args)
	{
		// converting int into integer
		int a = 20;
		Integer i = Integer.valueOf(a);// converting int into integer explicitly
		Integer j = a; // autoboxing now compiler will write Integer.valueOf(a) internally
		
		System.out.println(a+" "+i+" "+j);
	}
}