//Real usage of this() constructor call
class Student4
{
	int rollno, course, fees;
	String name;
	Student4(int rollno, String name, int course)
	{
		this.rollno = rollno;
		this.name = name;
		this.course = course;
	}
	Student4(int rollno, String name, int course, int fees)
	{
		this(rollno,name,course); // reusing constructor
		this.fees = fees;
	}
	void display()
	{System.out.println(rollno+" "+name+" "+course+" "+fees);}
}
public class Example7
{
	public static void main(String[] args)
	{
		Student4 s1 = new Student4(307, "Zayan", 5, 6500);
		Student4 s2 = new Student4(320, "Ammar", 4, 6000);
		s1.display();
		s2.display();
	}
}