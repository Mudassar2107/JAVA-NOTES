// java program to illustrate the 
// concept of multilevel inheritance
import java.io.*;
import java.lang.*;
import java.util.*;
class one1
{
	public void print_geek()
	{
		System.out.println("Geeks");
	}
}
class two1 extends one1
{
	public void print_for()
	{
		System.out.println("for");
	}
}
class three1 extends two1
{
	public void print_geek()
	{
		System.out.println("Geeks");
	}
}
 public class Main1
 {
	 public static void main(String[] args)
	 {
		 three1 g = new three1();
		 g.print_geek();
		 g.print_for();
		 g.print_geek();
	 }
 }