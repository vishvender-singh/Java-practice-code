import java.util.*;
public class VectorConstructorsAndUpdates
{
	public static void main(String args[])
	{
		Vector A=new Vector(20);
		Vector Q=new Vector(30,5);
		System.out.println(A.capacity());
		System.out.println(Q.capacity());
		A.addElement("Liberia");
		A.addElement("Ivory Coast");
		A.addElement("India");	
		System.out.println(A.size());
		System.out.println(A.capacity());
		A.trimToSize();
		System.out.println();
		A.setElementAt("Spain",1);
		A.insertElementAt("Slovakia",0);
		System.out.println(A);
	}
}