import javax.swing.*;

public class MonthCalendar 
{
    public static void main(String[] args) 
     {
        int year = Integer.parseInt(JOptionPane.showInputDialog("Year enter:"));
        int initMonth = Integer.parseInt(JOptionPane.showInputDialog("Initial Month enter:"));
        int initDate = Integer.parseInt(JOptionPane.showInputDialog("Enter Initial Date:"));
        String dayStr = JOptionPane.showInputDialog("Day on initial date:").toLowerCase();

        int initialDay = -1;
        switch (dayStr) 
         {
            case "monday": initialDay = 0; 
                             break;

            case "tuesday": initialDay = 1; 
                            break;
            case "wednesday": initialDay = 2; 
				break;

            case "thursday": initialDay = 3; 
				break;
	
            case "friday": initialDay = 4; 
                             break;

            case "saturday": initialDay = 5; 
				break;

            case "sunday": initialDay = 6; 
                             break;
            default:
                System.out.println("Invalid choice");
              
        }

        int targetMonth = Integer.parseInt(JOptionPane.showInputDialog("Enter month of targeted date (1-12):"));

        int initTotalDays = 0;
        for (int i = 1; i < initMonth; i++) 
         {
            if (i == 2) {
                initTotalDays += ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) ? 29 : 28;
            } else if (i == 4 || i == 6 || i == 9 || i == 11) {
                initTotalDays += 30;
            } else {
                initTotalDays += 31;
            }
        }
        initTotalDays += initDate;

        int targetTotalDays = 0;
        for (int i = 1; i < targetMonth; i++) 
         {
            if (i == 2) 
             {
                targetTotalDays += ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) ? 29 : 28;
            } else if (i == 4 || i == 6 || i == 9 || i == 11) 
            {
                targetTotalDays += 30;
            } 
            else 
            {
                targetTotalDays += 31;
            }
        }
        targetTotalDays++;

        int diff = targetTotalDays - initTotalDays;
        int firstDay = (initialDay + diff) % 7;

        int monthDays = 31;
        if (targetMonth == 2) 
         {
            monthDays = ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) ? 29 : 28;
        }
         else if (targetMonth == 4 || targetMonth == 6 || targetMonth == 9 || targetMonth == 11)
         {
            monthDays = 30;
        }

        System.out.println("\nM\tT\tW\tTh\tF\tS\tSun");
        for (int i = 0; i < firstDay; i++) 
        {
            System.out.print("\t");
        }

        for (int day = 1; day <= monthDays; day++) 
          {
            System.out.print(day + "\t");
            if ((day + firstDay) % 7 == 0) 
		{
                System.out.println();
                }
           }
        System.out.println();
    }
}
