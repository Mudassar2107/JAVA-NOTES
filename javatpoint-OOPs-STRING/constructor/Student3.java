// java program to overload constructor
class Student3
{
	int id;
	String name;
	int age;
	// constructor to initialize int and string
	Student3(int i,String n,int a)
	{
		id = i;
		name = n;
		age = a;
	}
	// constructor to initialize another obj
	Student3(Student3 m)
	{
		id = m.id;
		name = m.name;
		age = m.age;
	}
	void display()
	{
		System.out.println(id+" "+name+" "+age);
	}
	public static void main(String[] args)
	{
		Student2 s1 = new Student2(8901,"arman",35);
		Student2 s2 = new Student2(8902,"irfan",30);
		Student2 s3 = new Student2(8903,"ayan",20);
		s1.display();
		s2.display();
		s3.display();
	}
}