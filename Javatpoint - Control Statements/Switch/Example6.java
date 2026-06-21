//Java Nested Switch Statement
public class Example6
{
	public static void main(String[] args)
	{
		char branch = 'C';
		int collegeYear = 2;
		switch(collegeYear)
		{
			case 1:
			System.out.println("English, Maths, Science");
			break;
			case 2:
				switch(branch)
				{
					case 'C':
					System.out.println("Operating System, Java, Data Science");
					break;
					case 'E':
					System.out.println("Micro processors, Logic switching theory");
					break;
					case'M':
					System.out.println("Drawing, Manufacturing Machines");
					break;
				}
				break;
				case 3:
					switch(branch)
				{
					case 'C':
					System.out.println("Operating System, Java, Data Science");
					break;
					case 'E':
					System.out.println("Micro processors, Logic switching theory");
					break;
					case'M':
					System.out.println("Drawing, Manufacturing Machines");
					break;
				}
				break;
				case 4:
				switch(branch)
				{
					case 'C':
					System.out.println("Operating System, Java, Data Science");
					break;
					case 'E':
					System.out.println("Micro processors, Logic switching theory");
					break;
					case'M':
					System.out.println("Drawing, Manufacturing Machines");
					break;
				}
				break;
		}
	}
}