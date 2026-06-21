//Java LinkedList Example: Book
import java.util.*;
class Book
{
	int id, quantity;
	String name, author;
	Book(int id, String name, String author, int quantity)
	{
		this.id = id;
		this.name = name;
		this.author = author;
		this.quantity = quantity;
	}
}

public class Example4
{
	public static void main(String[] args)
	{
		LinkedList<Book> list = new LinkedList<Book>();
		Book b1 = new Book(605,"Let us C","Mudassar",32);
		Book b2 = new Book(645,"Java","GeeksforGeeks",12);
		Book b3 = new Book(708,"Coding Quiz","Hacker Rank",38);
		
		list.add(b1);
		list.add(b2);
		list.add(b3);
		
		for(Book b:list)
			System.out.println(b.id+" "+b.name+" "+b.author+" "+b.quantity);
	}
}