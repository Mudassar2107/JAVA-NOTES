import java.util.*;

public class Test2
{
	// driver code
	public static void main(String[] args)
	{
		String text = new String("Hello, My name is Mudassar");
		// splits the sentence by the delimeter passed as an argument
		String[] sentence = text.split("\\. ");
		System.out.println(Arrays.toString(sentence));
	}
}