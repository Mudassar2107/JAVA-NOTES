//Java Switch Statement with String
public class Example5
{
	public static void main(String[] args)
	{
		String learningLevel = "Good";
		int level = 0;
		switch(learningLevel)
		{
			case "Beginner": level = 1;
			break;
			case "Intermediate": level = 2;
			break;
			case "Expert": level = 3;
			break;
			case "Master": level = 4;
			break;
			default: level = 0;
			break;
		}
		System.out.println("Your Level is :" + level);
	}
}