public class StringBufferCapacity
{
	public static void main(String args[])
	{
		StringBuffer A =new StringBuffer("India");
		System.out.println(A.length());
		System.out.println(A.capacity());
			
		StringBuffer P =new StringBuffer();
		System.out.println(P.length());
		System.out.println(P.capacity());

		StringBuffer Q=new StringBuffer(50);
		System.out.println(Q.length());
		System.out.println(Q.capacity());

		StringBuffer M=new StringBuffer();
		M.append("India");
		M.append(" ,Indonesia");
		M.append(" ,Ireland");
		System.out.println(M);
		System.out.println(M.capacity());
	}
}