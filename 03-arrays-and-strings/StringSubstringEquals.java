public class StringSubstringEquals
{
	public static void main(String args[])
	{
		String A="Ice Age";
		String D=A.substring(4);
		System.out.println(D);
		String E=A.substring(0,3);
		System.out.println(E);
		String F=A.substring(1,5);
		System.out.println(F);
		String J="Earth";
		String K="earth";
		String L="EARTH";
		String M="Earth";
		System.out.println(J.equals(M));
		System.out.println(J.equalsIgnoreCase(K));
		System.out.println(K.equalsIgnoreCase(L));
		String P="ear";
		System.out.println(J.equals(P));
	}
}