//Finding Month Example
public class Example2
{
	public static void main(String[] agrs)
	{
		int month = 13;
	String monthName = "";
	switch(month)
	{
		case 1: monthName = "1 - Jan";
		break;
		case 2: monthName = "2 - Feb";
		break;
		case 3: monthName = "3 - March";
		break;
		case 4: monthName = "4 - April";
		break;
		case 5: monthName = "5 - May";
		break;
		case 6: monthName = "6 - June";
		break;
		case 7: monthName = "7 - July";
		break;
		case 8: monthName = "8 - August";
		break;
		case 9: monthName = "9 - Sep";
		break;
		case 10: monthName = "10 - Oct";
		break;
		case 11: monthName = "11 - Nov";
		break;
		case 12: monthName = "12 - Dec";
		break;
		default: System.out.println("Invalid Month");
	}
	System.out.println(monthName);
	}
}