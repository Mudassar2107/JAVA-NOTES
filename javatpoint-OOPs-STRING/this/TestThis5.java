class Student 
{
	int rollno;
	String name,course;
	float fee;
	Student(int rollno,String name,String course)
	{
	this.rollno=rollno;
	this.name=name;
	this.course=course;
	}
	Student(int rollno,String name,String course,float fee)
	{
		this(rollno,name,course);// reusing constructor
		this.fee=fee; 
	}
	void display()
{
	System.out.println(rollno+" "+name+" "+course+" "+fee);
}
}

class TestThis5
{
	public static void main(String[] args)
	{
		Student s1 = new Student(901,"ajaz","commerce",5000f);
		Student s2 =new Student(902,"adnan","java",2000f);
		Student s3 =new Student(903,"zayan","maths",3000f);
		s1.display();
		s2.display();
		s3.display();
	}
}