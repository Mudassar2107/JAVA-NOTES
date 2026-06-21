//Java ArrayList Example: Book
import java.util.*;
class Book
{
	int id, quantity;
	String name, author, puslisher;
	Book(int id, String name, String author, String puslisher, int quantity)
	{
		this.id=id;
		this.name=name;
		this.author=author;
		this.puslisher=puslisher;
		this.quantity=quantity;
	}
}

public class Example10
{
	public static void main(String[] args)
	{
		ArrayList<Book> list = new ArrayList<Book>();
		
		Book b1 = new Book(301,"Let us C","Yashwant","BPB",6);
		Book b2 = new Book(302,"Java","Javatpoint","Google",9);
		Book b3 = new Book(303,"Operating System","Galvin","Wiley",10);
		list.add(b1);
		list.add(b2);
		list.add(b3);
		for(Book b:list)
			System.out.println(b.id+" "+b.name+" "+b.author+" "+b.puslisher+" "+b.quantity);
	}
}