// java program to demonstrate the use of static variable
class Student
{
	int rollno; // instance variable
	String name;
	static String college = "PIT";
	// constructor
	Student(int r,String n)
	{
		rollno = r;
		name = n;
	}
	// method to display the values
	void display()
	{
		System.out.println(rollno+" "+name+" "+college);
	}
	
}
class TestStatic
{
	public static void main(String[] args)
	{
		Student s1 = new Student(101,"Imran");
		Student s2 = new Student(102,"Affan");
		// we can change the college name of all obj by the single line code
		// Student.college = "VIT";
		s1.display();
		s2.display();
	}
}