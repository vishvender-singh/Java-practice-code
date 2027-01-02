import java.util.*;
public class VectorTravesalAndRemoval
{
	public static void main(String args[])
	{	
		Vector Q=new Vector();
		Q.addElement("Bahrain");
		Q.addElement("Qatar");
		Q.addElement("Jordan");
		System.out.println("Countries are :");
		for(int i=0;i<Q.size();i++)
		{
			System.out.println(Q.elementAt(i));
		}
		Q.removeElementAt(1);
		Q.removeElement("Jordan");
		Q.removeAllElements();
		System.out.println(Q.size());
		Q.addElement("Iran");
		Q.addElement("Iraq");
		Q.addElement("Somalia");
		Q.setSize(2);
		System.out.println(Q);
		
	}
}