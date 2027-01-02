import java.util.*;
public class VectorBasicOperations
{
	public static void main(String args[])
	{
		Vector Q=new Vector();
		Q.addElement("India");
		Q.addElement("Norway");
		Q.addElement("Fiji");
		System.out.println(Q);
		System.out.println(Q.capacity());
		System.out.println(Q.size());
		System.out.println(Q.isEmpty());
		System.out.println(Q.elementAt(1));
	}
}