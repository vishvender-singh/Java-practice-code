import javax.swing.*;

// Write a Java program to find longest Palindrome substring within a string.
public class LongestPalindromicSubstring
{
    public static void main(String args[])
    {
        String Q = JOptionPane.showInputDialog("Enter a String ");
        String longest = "";
        int i, j, k, flag;

        for (i=0; i<Q.length();i++)
        {
            for (j =i+1; j<=Q.length(); j++)
            {
                String sub = Q.substring(i, j);
                String rev = "";
                flag=0;

                for (k=sub.length()-1; k>=0; k--)
                {
                    rev=rev+sub.charAt(k);
                }

                if (sub.equals(rev))
                {
                    flag = 1;
                }

                if (flag==1)
                {
                    if (sub.length()>longest.length())
                    {
                        longest=sub;
                    }
                }
            }
        }

        System.out.println("Longest Palindromic Substring is " + longest);
    }
}
