public class StringCharAccess
{
	public static void main(String args[])
	{
		String A="Earth";
		System.out.println(A.charAt(0));
		System.out.println(A.charAt(2));
		char N=A.charAt(2);
		System.out.println(N);
		char M[]=A.toCharArray();
		System.out.println("Data in M is :");
		for(int i=0;i<M.length;i++)
		{	
			System.out.println(M[i]);
		}
	}
}