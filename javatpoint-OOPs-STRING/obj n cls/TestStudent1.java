// java program to demosntrate having the main another class
// creating student class.
class Student
{
	// defining fields
	int id; // field or data member or instance variable
	String name;
}

// creating another class TestStudent1 which contains the main method
class TestStudent1
{
	public static void main(String[] args)
	{
	
	Student s1 = new Student();
    Student s2 = new Student(); 
	s1.id = 8901;
	s1.name = "Mudassar Sayeed";
	s2.id = 8905;
	s2.name = "Md.Ajaz";
	System.out.println(s1.id);
	System.out.println(s1.name);
	
	System.out.println(s2.id);
	System.out.println(s2.name);
	}
}