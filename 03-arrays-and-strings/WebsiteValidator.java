import javax.swing.*;
public class WebsiteValidator
{
	public static void main(String args[])
	{
		String Q=JOptionPane.showInputDialog("enter a string");
		Q=Q.toLowerCase();
		
		if (Q.startsWith("www.")==true && Q.endsWith(".com")==true && Q.indexOf(" ")==-1)
		{
			char D=Q.charAt(4);
			
			if(D>='a' && D<='z')
			{
				System.out.println("valid website address");
	
			}
			else
			{
				System.out.println("invalid server name ");
			}

		}
		else
		{
			System.out.println("invalid website address");
		}
	}
}