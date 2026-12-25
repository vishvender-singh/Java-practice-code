public class StringBufferModifyReverse
{	
	public static void main(String args[])
	{
		StringBuffer Q=new StringBuffer("Ice");
		Q.setCharAt(0,'A');
		System.out.println(Q);
		Q.setCharAt(1,'r');
		System.out.println(Q);
		
		StringBuffer A=new StringBuffer("Switzerland");
		A.replace(0,7,"Fin");
		System.out.println(A);
		StringBuffer M=new StringBuffer("Loop");
		System.out.println(M.length());
		M.reverse();
		System.out.println(M);
		String J=M.toString();
		System.out.println(J);
	}
}