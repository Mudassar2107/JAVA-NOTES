//we have used different date formats using SimpleDateFormat class.
import java.text.SimpleDateFormat;
import java.util.Date;
public class DateEg2
{
	public static void main(String[] args) throws Exception
	{
		String sDate1 = "28/07/2021";
		String sDate2 = "28-07-2021";
		String sDate3 = "07 28 2021";
		String sDate4 = "Wed, Jul 28 2021";
		String sDate5 = "Wed, Jul 28 2021 2:41:15";
		String sDate6 = "28-Jul-2021 2:41:15";
		
		SimpleDateFormat formatter1 = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat formatter2 = new SimpleDateFormat("dd-MM-yyyy");
		SimpleDateFormat formatter3 = new SimpleDateFormat("MM dd, yyyy");
		SimpleDateFormat formatter4 = new SimpleDateFormat("E, MMM dd yyyy");
		SimpleDateFormat formatter5 = new SimpleDateFormat("E, MMM dd yyyy HH:mm:ss");
		SimpleDateFormat formatter6 = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
		
		Date date1 = formatter1.parse(sDate1);
		Date date2 = formatter2.parse(sDate2);
		Date date3 = formatter3.parse(sDate3);
		Date date4 = formatter4.parse(sDate4);
		Date date5 = formatter5.parse(sDate5);
		Date date6 = formatter6.parse(sDate6);
		
		System.out.println(sDate1+"\t"+date1);
		System.out.println(sDate2+"\t"+date2);
		System.out.println(sDate3+"\t"+date3);
		System.out.println(sDate4+"\t"+date4);
		System.out.println(sDate5+"\t"+date5);
		System.out.println(sDate6+"\t"+date6);
	}
}