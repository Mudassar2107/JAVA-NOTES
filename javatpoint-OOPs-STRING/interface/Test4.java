interface Printable
{
	void print();
}
interface Showable extends Printable
{
	void show();
}
class Test4 implements Showable
{
public void print() {System.out.println("Hey,I'm Mudassar");}
public void show() {System.out.println("Welcome to my coding zone");}

public static void main(String[] args) 
{
	Test4 obj = new Test4();
	obj.print();
	obj.show();
}

}