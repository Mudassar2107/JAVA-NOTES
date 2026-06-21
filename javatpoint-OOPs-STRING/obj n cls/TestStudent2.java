class Student
{
	int rollno;
	String name;
	void insertRecord(int r,String n)
	{
		rollno = r;
		name = n;
	}
	void displayInfo()
	{
		System.out.println(rollno+ " " +name);
	}
}
class TestStudent2
{
	public static void main(String[] args)
	{
		Student s1 = new Student();
		Student s2 = new Student();
		s1.insertRecord(801,"Adnan");
		s2.insertRecord(802,"Mudassar");
		s1.displayInfo();
		s2.displayInfo();
	}
}