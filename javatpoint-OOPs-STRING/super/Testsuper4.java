class Person
{
	int id;
	String name;
	Person(int id,String name)
	{
		this.id=id;
		this.name=name;
	}
}
class Emp extends Person
{
	float salary;
	Emp(int id,String name,float salary)
	{
		super(id,name); // reusing parent constructor
		//super.id;
		//super.name;
		this.salary=salary;
	}
	void display()
	{
		System.out.println(id+" "+name+" "+salary);
	}
}
class Testsuper4
{
	public static void main(String[] args)
	{
		Emp e1 = new Emp(1,"ajaz",50000f);
		Emp e2 = new Emp(2,"akramz",50000f);
		e1.display();
		e2.display();
	}
}