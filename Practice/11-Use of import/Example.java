package pack1;
import pack2.Student;
public class Example
{
	public static void main(String[] args)
	{
		Student s = new Student();
		s.setRollno(25);
		s.setName("Mudassar Sayeed");
		System.out.println("Rollno: " + s.getRollno());
		System.out.println("Name: " + s.getName());
	}
}