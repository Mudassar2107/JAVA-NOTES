// java program to overload constructor
class Student4
{
	int id;
	String name;
	int age;
	// creating two arg constructor
	Student4(int i,String n,int a)
	{
		id = i;
		name = n;
		int age = a;
	}
	
	Student4(){}
	
	void display()
	{
		System.out.println(id+" "+name+" "+age);
	}
	
	public static void main(String[] args)
	{
		Student4 s1 = new Student4(8901,"arman",35);
		Student4 s2 = new Student4();
		s2.id = s1.id;
		s2.name = s1.name;
		s2.age = s1.age;
		s1.display();
		s2.display();
	}
}