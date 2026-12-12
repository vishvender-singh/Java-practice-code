/*
 * Program: Concatenate two strings by omitting duplicate boundary character.
 * Example: "abc" + "cat" -> "abcat"
 */

import java.util.Scanner;

public class OmitDuplicateChar
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        StringBuffer firstStr = new StringBuffer(sc.nextLine());

        System.out.print("Enter second string: ");
        StringBuffer secondStr = new StringBuffer(sc.nextLine());

        if (firstStr.length() > 0 && secondStr.length() > 0)
        {
            char lastChar = Character.toLowerCase(firstStr.charAt(firstStr.length() - 1));
            char firstChar = Character.toLowerCase(secondStr.charAt(0));

            if (lastChar == firstChar)
            {
                secondStr.deleteCharAt(0);
            }
        }

        firstStr.append(secondStr);
        System.out.println("Result: " + firstStr);
        sc.close();
    }
}
