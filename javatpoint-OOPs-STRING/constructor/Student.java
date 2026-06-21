// let us see another example of default constructor
// which display the default values
class Student
{
	int id;
	String name;
	// method to display the value of id and name
	void display()
	{
		System.out.println(id+" "+name);
	}
	public static void main(String[] args)
	{
		// creating objs
		Student s1 = new Student();
		Student s2 = new Student();
		s1.display();//displaying value of obj
		s2.display();
	}
}