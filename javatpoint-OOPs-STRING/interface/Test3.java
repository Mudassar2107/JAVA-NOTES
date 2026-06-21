//Q) Multiple inheritance is not supported through class in java, but it is possible
//by an interface, why?
//As we have explained in the inheritance chapter, multiple inheritance is not supported in the case of 
//class because of ambiguity. However, it is supported in case of an interface because there is no 
//ambiguity. It is because its implementation is provided by the implementation class. For example:

interface printable
{
	void print();
}
interface showable
{
	void print();
}
class Test3 implements printable,showable
{
public void print() {System.out.println("Hey,I'm Mudassar");}
//public void show() {System.out.println("Welcome to my coding zone");}

public static void main(String[] args) 
{
	Test3 obj = new Test3();
	obj.print();
	//obj.show();
}

}