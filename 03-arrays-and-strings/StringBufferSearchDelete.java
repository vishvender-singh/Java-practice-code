public class StringBufferSearchDelete
{
	public static void main(String args[])
	{
		StringBuffer A=new StringBuffer("Sun and Sunshine");
		System.out.println(A.indexOf("Sun"));
		System.out.println(A.indexOf("Sun",3));
		System.out.println(A.lastIndexOf("Sun"));
		System.out.println(A.charAt(2));
		System.out.println(A.substring(8));
		A.deleteCharAt(3);
		System.out.println(A);
		A.delete(3,6);
		System.out.println(A);
	}
}