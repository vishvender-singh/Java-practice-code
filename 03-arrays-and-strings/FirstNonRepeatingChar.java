// Write a Java program to find first non-repeating character in a string.

import javax.swing.*;
public class FirstNonRepeatingChar
{
     public static void main(String args[])
     {
               
             String Q = JOptionPane.showInputDialog("Enter a String ");
              int flag=1,i,j;
              for(i=0 ;i<Q.length();i++)
		{
			char M=Q.charAt(i);
                        for(j=i+1;j<Q.length();j++)
                         {
                                flag=1;
                                  char N=Q.charAt(j);
                                   if(M==N)
 				{
                                    flag=0;
                                    break;
				}

                           }
                     if(flag==1)
			
			{
                           System.out.println("first non repeative character is " + M);
                           break;
			}
		}
     }  
}
