public class StringBufferAppendInsert
{
	public static void main(String args[])
	{
		StringBuffer A=new StringBuffer("catch");
		A.append(' ');
		A.append(22);
		A.append(" A novel");
		System.out.println(A);
		StringBuffer Q=new StringBuffer("Odyssey");
		Q.insert(0,"space");
		System.out.println(Q);
		Q.insert(0,':');
		System.out.println(Q);
		Q.insert(0,2001);
		System.out.println(Q);
		Q.insert(5,"A ");	
		System.out.println(Q);
	}
}