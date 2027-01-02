import java.util.*;
public class StackSearchDemo
{
	public static void main(String args[])
	{
		Stack Q=new Stack();
		System.out.println(Q.empty());
		Q.push("Australia");
		Q.push("Austria");
		Q.push("Sweden");
		Q.push("Monaco");
		System.out.println(Q.search("China"));
		System.out.println(Q.search("Australia"));
		System.out.println(Q.search("Sweden"));
	}
}