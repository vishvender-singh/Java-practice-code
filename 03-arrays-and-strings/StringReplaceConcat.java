// Program has methods : startsWith, endsWith, concat, replace, replaceAll, replaceFirstpublic class StringReplaceConcat
 public class StringReplaceConcat
{
	public static void main(String args[])
	{
		String A="Iron Sunrise";
		System.out.println(A.startsWith("Iron"));
		System.out.println(A.startsWith("iron"));
		System.out.println(A.startsWith("ron"));
		System.out.println(A.startsWith("ron",1));
		System.out.println(A.endsWith("rise"));
                String D="Sun";
		String E="Rise";
		String F=D.concat(E);
		System.out.println(F);
		String J="Clock";
		String K=J.replace('o','i');
		System.out.println(K);
		String M="Sun and Sunshine";
		String N=M.replaceAll("Sun","Moon");
		System.out.println(N);
		String P=M.replaceFirst("Sun","Moon");
		System.out.println(P);


	}
}
