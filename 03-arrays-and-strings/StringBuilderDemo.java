public class StringBuilderDemo
{	
	public static void main(String args[])
	{	
		StringBuilder A=new StringBuilder("Rain");
		A.append("bow");
		System.out.println(A);
		A.insert(0,"one");
		System.out.println(A);
	}
}