public class StringIndexSearch
{
	public static void main(String args[])
	{
		String A="The City & The City";
		System.out.println(A.indexOf('T'));
		System.out.println(A.indexOf('e'));
		System.out.println(A.indexOf('T',3));
		System.out.println(A.indexOf("City",10));
		System.out.println(A.indexOf("Ice"));
		System.out.println(A.indexOf("city"));	
		System.out.println(A.lastIndexOf("City"));
		System.out.println(A.lastIndexOf("City",10));
		System.out.println(A.lastIndexOf("he"));
		System.out.println(A.lastIndexOf('e',11));
		System.out.println(A.lastIndexOf('e',1));
	}
}