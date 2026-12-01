// Write a Java program to find length of the longest substring of a given string without repeating characters.
import javax.swing.*;
public class LongestUniqueSubstring
{
    public static void main(String args[])
    {
        String Q = JOptionPane.showInputDialog("Enter a String ");
        int i, j, k, flag;
        int maxLen = 0;

        for (i = 0; i < Q.length(); i++)
        {
            for (j = i; j < Q.length(); j++)
            {
                flag = 1;
                for (k = i; k < j; k++)
                {
                    if (Q.charAt(k) == Q.charAt(j))
                    {
                        flag = 0;
                        break;
                    }
                }

                if (flag == 0)
                {
                    break;
                }

                int currentLen = j - i + 1;
                if (currentLen > maxLen)
                {
                    maxLen = currentLen;
                }
            }
        }

        System.out.println("Length of longest substring without repeating characters is " + maxLen);
    }
}