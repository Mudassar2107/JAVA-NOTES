//User-defined class objects in Java ArrayList
//Java ArrayList Example: Student
import java.util.*;
class Student
{
	int rollno, age;
	String name;
	Student(int rollno, String name, int age)
	{
		this.rollno = rollno;
		this.name = name;
		this.age = age;
	}
}

//import java.util.*;
public class Example9
{
	public static void main(String[] args)
	{
	Student s1 = new Student(201, "Mudassar", 21);
	Student s2 = new Student(210, "Zayan", 12);
	Student s3 = new Student(215, "Ammar", 10);
	
	ArrayList<Student> al = new ArrayList<Student>();
	al.add(s1);
	al.add(s2);
	al.add(s3);
	
	/*Iterator itr = al.iterator();
	while(itr.hasNext())
	{
		Student st = (Student)itr.next();
		System.out.println(st.rollno+" "+st.name+" "+st.age);
	}*/
	for(Student st:al)
		System.out.println(st.rollno+" "+st.name+" "+st.age);
	}
}