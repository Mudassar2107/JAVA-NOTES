//1) this: can be used to refer current class instance variable
//Understanding the problem without this keyword.
class Student1
{
	int rollno, fees;
	String name;
	Student1(int rollno, String name, int fees)
	{
		rollno=rollno;
		name=name;
		fees=fees;
	}
	void display()
	{System.out.println(rollno+" "+name+" "+fees);}
}
public class Example1
{
	public static void main(String[] args)
	{
		Student1 s1 = new Student1(101, "Zayan", 500);
		Student1 s2 = new Student1(102, "Ammar", 600);
		s1.display();
		s2.display();
	}
}