import javax.swing.*;
public class LowercaseVowelCounter
{
	public static void main(String args[])	
	{
		String Q=JOptionPane.showInputDialog("Enter a string");	
		int count=0;
		for(int i=0;i<Q.length();i++)
		{
			char M=Q.charAt(i);
			
			if(M=='u'||M=='o'||M=='i'||M=='e'||M=='a')
			{
				count++;
			}
		}
		JOptionPane.showMessageDialog(null,"count of lower case vowel is :"+count);
	}	
}