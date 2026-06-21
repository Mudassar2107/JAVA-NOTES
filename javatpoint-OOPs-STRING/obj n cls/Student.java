// java program to illustrate how to define a class and fields
// defining a student class.
class Student
{
	// defining fields
	int id; // field or data member or instance variable
	String name;
	// creating main method inside the Student class
	public static void main(String[] args)
	{
	// creating an obj or instance
	Student s1 = new Student(); // creating an obj of student
	// printing values of the obj
	s1.id = 8901;
	s1.name = "Mudassar Sayeed";
	System.out.println(s1.id); // accessing member through reference variable
	System.out.println(s1.name);
	}
}