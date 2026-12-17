/*
 * Program: 24-Hour Console Digital Clock
 * Description: Simulates a real-time 24-hour clock in the console using Thread.sleep().
 */

import java.util.Scanner;

public class DigitalClock24Hr
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Hour (0-23): ");
        int h = sc.nextInt();

        System.out.print("Enter Minute (0-59): ");
        int m = sc.nextInt();

        System.out.print("Enter Second (0-59): ");
        int s = sc.nextInt();

        if(h < 0 || h > 23 || m < 0 || m > 59 || s < 0 || s > 59)
        {
            System.out.println("Invalid time entered.");
            return;
        }

        while(true)
        {
            System.out.printf("\t%02d:%02d:%02d\n", h, m, s);

            try
            {
                Thread.sleep(1000);
            }
            catch(Exception e)
            {
                System.out.println(e);
            }

            s++;

            if(s == 60)
            {
                s = 0;
                m++;

                if(m == 60)
                {
                    m = 0;
                    h++;

                    if(h == 24)
                    {
                        h = 0;
                    }
                }
            }
        }
    }
}
