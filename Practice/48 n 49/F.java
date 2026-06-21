// program to count number
// of employees working
// in a company

class Employee
{
	private int ID;
	private String name;
	private int age;
	private static int nextId=1;
	// it is made static because it
	// is keep common among all and
	// shared by all objs
	public Employee(String name,int age)
	{
		this.name = name;
		this.age = age;
		this.ID = nextId++;
	}
	public void show()
	{
		System.out.println("Id="+ID+"\nName="+name+"\nAge="+age);
	}
	public void showNextId()
	{
		System.out.println("Next employee id will be="+nextId);
	}
}

class F
{
	public static void main(String[] args)
	{
		Employee E = new Employee("Mudassar",27);
		Employee F = new Employee("Barkat",29);
		Employee G = new Employee("Arkam",38);
		E.show();
		F.show();
		G.show();
		E.showNextId();
		F.showNextId();
		G.showNextId();
		{
			// it is sub block to keep
			// all those interns.
			Employee X = new Employee("Rehan",22);
			Employee Y = new Employee("Zayan",20);
			X.show();
			Y.show();
			X.showNextId();
			Y.showNextId();
		}
		// after counting this brace, X and Y
		// will be removed. therefore,
		// now it should show nextId as 4
		E.showNextId(); // output of this line
		// should be 4 but it will give 6 as output.
	}
}