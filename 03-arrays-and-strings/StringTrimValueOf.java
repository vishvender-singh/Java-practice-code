public class StringTrimValueOf
{
	public static void main(String args[])
	{
		String A="  ART ";
		System.out.println(A.length());
		String D=A.trim();
		System.out.println(D.length());
		int x=100;
		String y=String.valueOf(x);
		double P=3.147;
		String R=String.valueOf(P);
		System.out.println(R);
		System.out.println(y);
	}
}