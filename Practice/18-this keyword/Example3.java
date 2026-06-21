//Program where this keyword is not required
class Student3
{
	int rollno, fees;
	String name;
	Student3(int r, String n, int f)
	{
		rollno = r;
		name = n;
		fees = f;
	}
	void display()
	{System.out.println(rollno+" "+name+" "+fees);}
}
public class Example3
{
	public static void main(String[] args)
	{
		Student3 s1 = new Student3(401, "Qais", 5500);
		Student3 s2 = new Student3(402, "Qamar", 7500);
		s1.display();
		s2.display();
	}
}