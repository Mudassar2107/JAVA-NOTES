public class Emp
{
	int id;
	String name;
	Address address;
	
	public Emp(int id,String name,Address address)
	{
		this.id=id;
		this.name=name;
		this.address=address;
	}
	void display()
	{
		System.out.println(id+" "+name);
		System.out.println(address.city+" "+address.state+" "+address.country);
	}
	public static void main(String[] args)
	{
		Address address1 = new Address("kol","WB","India");
		Address address2 = new Address("JM","Delhi","India");
		
		Emp e1 = new Emp(301,"farhan",address1);
		Emp e2 = new Emp(302,"farheen",address2);
		
		e1.display();
		e2.display();
	}
}