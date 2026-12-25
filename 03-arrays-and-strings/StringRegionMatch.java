public class StringRegionMatch
{
	public static void main(String args[])
	{	
		String A="Clock";
		String D="locker";
		System.out.println(A.regionMatches(1,D,0,3));
		System.out.println(A.regionMatches(0,D,0,3));
	}
}