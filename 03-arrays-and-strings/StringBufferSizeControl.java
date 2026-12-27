public class StringBufferSizeControl
{
	public static void main(String args[])
	{
		StringBuffer A=new StringBuffer("Norway");
		System.out.println(A.capacity());
		System.out.println(A.length());
	
		A.trimToSize();
		System.out.println(A.capacity());
		A.setLength(3);
		System.out.println(A);
		
		StringBuffer P=new StringBuffer();
		System.out.println(P.capacity());
		P.ensureCapacity(25);
		System.out.println(P.capacity());
		P.ensureCapacity(100);
		System.out.println(P.capacity());

	}
}