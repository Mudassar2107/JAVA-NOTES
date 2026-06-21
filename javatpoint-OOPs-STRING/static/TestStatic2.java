// java program to demonstrate the use of static method
class Student
{
	int id;
	String name;
	static String college = "Poona College";
	
	// static method to change the value of static variable
	static void change()
	{
	college = "Abeeda College";
	}
	
	Student(int i,String n)
	{
		id = i;
		name = n;
	}
	void display()
	{
		System.out.println(id+" "+name+" "+college);
	}
}
class TestStatic2
{
	public static void main(String[] args)
	{
		Student.change();
		Student s1 = new Student(5601,"kamal");
		Student s2 = new Student(5602,"salman");
		Student s3 = new Student(5603,"sayeed");
		s1.display();
		s2.display();
		s3.display();
	}
}