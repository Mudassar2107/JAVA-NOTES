class Student1
{
	int id;
	String name;
	// creating a parameterized constructor
	Student1(int i,String n)
	{
		id = i;
		name = n;
	}
	// method to display the value
	void display()
	{
		System.out.println(id+" "+name);
	}
	 public static void main(String[] args)
	 {
		Student1 s1 = new Student1(8901,"mudassar");
		s1.display(); //calling method to display the value of obj
		Student1 s2 = new Student1(8902,"adnan");
		s2.display();
	 }
}