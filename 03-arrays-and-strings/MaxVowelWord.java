// return word with maximum vowel
import javax.swing.*;
public class MaxVowelWord
{
    public static void main(String args[])
	{
		String A=JOptionPane.showInputDialog("enter a string");
                int i,count=0,flag=-1,max=0,f=0;
                for(i=0;i<A.length();i++)
                 {
                      char a=A.charAt(i);			
                       if(a=='a'|| a=='e'|| a=='i'|| a=='o'|| a=='u')
			{
				count++;
			}
                      
                       if(A.charAt(i)==' ' || i==(A.length()-1))
			{ 
                                 flag++;
                                if(count>max)
                                {
				      max=count;
                                        f=flag; 
                                        
				}
                                   count=0;  
                                
				
                                
                               
                                
			}
		}
                String Q[]=A.split(" ");
                System.out.println(Q[f]);
	}
}