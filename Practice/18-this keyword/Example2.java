//1) this: can be used to refer current class instance variable
//Solution of the above problem by this keyword
class Student2
{
	int rollno, fees;
	String name;
	Student2(int rollno, String name, int fees)
	{
		this.rollno = rollno;
		this.name = name;
		this.fees = fees;
	}
	void display()
	{System.out.println(rollno+" "+name+" "+fees);}
}
public class Example2
{
	public static void main(String[] args)
	{
		Student2 s1 = new Student2(201, "Rehan", 6200);
		Student2 s2 = new Student2(202, "Hanifa", 8200);
		s1.display();
		s2.display();
	}
}