// Write a Java program to find the maximum occurring character in a string.

import javax.swing.*;
public class MaxOccurringChar
{
    public static void main(String args[])
    {
        String Q = JOptionPane.showInputDialog("Enter a String ");
        int i, j, count;
        int maxCount = 0;
        char maxChar = ' ';

        for (i = 0; i < Q.length(); i++)
        {
            char M = Q.charAt(i);

            if (M == ' ')
            {
                continue;
            }

            count = 0;
            for (j = 0; j < Q.length(); j++)
            {
                if (M == Q.charAt(j))
                {
                    count++;
                }
            }

            if (count > maxCount)
            {
                maxCount = count;
                maxChar = M;
            }
        }

        System.out.println("Maximum occurring character is " + maxChar);
    }
}