public class StringSplitDemo
{
	public static void main(String args[])
	{
		String A="The Time Machine";
		String Q[]=A.split(" ");
		System.out.println("Parts of A are");
		for(int i=0;i<Q.length;i++)
		{
			System.out.println(Q[i]);
		}
	}
}