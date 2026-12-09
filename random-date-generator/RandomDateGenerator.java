import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class RandomDateGenerator {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);
        System.out.print("Enter the year: ");
        int year = userInput.nextInt();

        int[] date = generateRandomDate(year);
        System.out.println("Random date (DD/MM): " + date[0] + "/" + date[1]);
    }

    public static int[] generateRandomDate(int year) {
        int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int[] daysInLeapYearMonth = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int[] date = new int[2];

        boolean isLeapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

        if (isLeapYear) {
            int day = ThreadLocalRandom.current().nextInt(1, 367);
            int monthIndex = 0;
            while (monthIndex < 12 && day > daysInLeapYearMonth[monthIndex]) {
                day -= daysInLeapYearMonth[monthIndex];
                monthIndex++;
            }
            date[0] = day;
            date[1] = monthIndex + 1;
        } else {
            int day = ThreadLocalRandom.current().nextInt(1, 366);
            int monthIndex = 0;
            while (monthIndex < 12 && day > daysInMonth[monthIndex]) {
                day -= daysInMonth[monthIndex];
                monthIndex++;
            }
            date[0] = day;
            date[1] = monthIndex + 1;
        }

        return date;
    }
}
