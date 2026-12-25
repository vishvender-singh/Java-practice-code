public class StringComparison
{
	public static void main(String args[])
	{
		String	A="Art";
		String Q="any";
		String D="car";
		String E="art";
		String F="art";
		System.out.println(E.compareTo(F));
		System.out.println(F.compareTo(A));
		System.out.println(A.compareTo(E));
		System.out.println(A.compareTo(D));
		System.out.println(Q.compareTo(E));
		System.out.println(A.compareToIgnoreCase(E));
	}
}