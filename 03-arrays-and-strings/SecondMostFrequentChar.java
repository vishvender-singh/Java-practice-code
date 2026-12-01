// Write a Java program to find the second most frequent character in a given string.

import javax.swing.*;

public class SecondMostFrequentChar
{
    public static void main(String args[])
    {
        String Q = JOptionPane.showInputDialog("Enter a String ");
        int i, j, count;
        int firstMax = 0, secondMax = 0;
        char firstChar = ' ', secondChar = ' ';

        for (i = 0; i < Q.length(); i++)
        {
            char M = Q.charAt(i);
            count = 0;

            for (j = 0; j < Q.length(); j++)
            {
                if (M == Q.charAt(j))
                {
                    count++;
                }
            }

            if (count > firstMax)
            {
                secondMax = firstMax;
                secondChar = firstChar;
                firstMax = count;
                firstChar = M;
            }
            else if (count > secondMax && count < firstMax)
            {
                secondMax = count;
                secondChar = M;
            }
        }

        if (secondMax > 0)
        {
            System.out.println("Second most frequent character is " + secondChar);
        }
        else
        {
            System.out.println("No second most frequent character found");
        }
    }
}
