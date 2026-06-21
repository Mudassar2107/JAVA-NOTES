//Java String to Date Example
import java.text.SimpleDateFormat;
import java.util.Date;
public class DateEg1
{
	public static void main(String[] args) throws Exception
	{
		String sDate1 = "28/07/2021";
		Date date1 = new SimpleDateFormat("dd/MM/yyyy").parse(sDate1);
		System.out.println(sDate1+"\t"+date1);
	}
}