import java.util.*;
public class VectorSearchMethods
{
	public static void main(String args[])
	{
		Vector Q=new Vector();
		Q.addElement("Belgium");
		Q.addElement("Itlay");
		Q.addElement("Germany");
		System.out.println(Q.firstElement());
		System.out.println(Q.lastElement());
		System.out.println(Q.contains("India"));
		Q.addElement("Itlay");
		System.out.println(Q.indexOf("Itlay"));
		System.out.println(Q.lastIndexOf("Itlay"));
		System.out.println(Q.indexOf("Itlay",2));
		

	}
}