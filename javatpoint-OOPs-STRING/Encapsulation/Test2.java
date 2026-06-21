public class Test2
{
	public static void main(String[] args)
	{
		Account ac= new Account();
		
		ac.setAcc_no(523894652L);
		
		ac.setName("Adnan");
		
		ac.setEmail("adnan2121@gmail.com");
		
		ac.setAmount(50000f);
		
		System.out.println(ac.getAcc_no()+" "+ac.getName()+" "+ac.getEmail()+" "+ac.getAmount());
	}
}