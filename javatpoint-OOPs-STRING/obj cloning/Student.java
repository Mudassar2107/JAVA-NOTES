class Student implements Cloneable
{
	int rollno;
	String name;
	int age;
	
	Student(int rollno,String name,int age)
	{
		this.rollno=rollno;
		this.name=name;
		this.age=age;
	}
	
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
	
	public static void main(String[] args)
	{
		try
		{
			Student s1 = new Student(100,"Mudassar",21);
			Student s2 = (Student)s1.clone();
			
			System.out.println(s1.rollno+" "+s1.name);
			System.out.println(s2.rollno+" "+s2.name);
		}catch(CloneNotSupportedException c){}
	}
}