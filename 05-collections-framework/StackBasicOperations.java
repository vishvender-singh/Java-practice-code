import java.util.*;
public class StackBasicOperations
{
	public static void main(String args[])
	{
		Stack A=new Stack();
		A.push("Cuba");
		A.push("Ireland");
		A.push("Belarus");
		A.push("India");
		System.out.println(A.size());
		System.out.println(A.empty());
		System.out.println(A.peek());
		System.out.println(A.pop());
		System.out.println(A.pop());
		System.out.println(A.peek());
	}
}