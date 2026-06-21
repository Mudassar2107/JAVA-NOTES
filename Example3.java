public class Example3
{
	int roll_no;
	String name;
	String address;
	int mobile_no;
	
	public static void main(String[] args)
	{
		Example3 e1 = new Example3();
		e1.roll_no = 1;
		e1.name = "Tausif";
		e1.address = "Ballygung Road";
		e1.mobile_no = 9874562;
		System.out.println("Name is: "+e1.name+"\nRoll number is: "+e1.roll_no+"\nAddress is: "+e1.address+"\nMobile number is: "+e1.mobile_no);
		
		Example3 e2 = new Example3();
		e2.roll_no = 2;
		e2.name = "Sahil";
		e2.address = "Topsia Road";
		e2.mobile_no = 65478;
		System.out.println("\nName is: "+e2.name+"\nRoll number is: "+e2.roll_no+"\nAddress is: "+e2.address+"\nMobile number is: "+e2.mobile_no);
	}
}