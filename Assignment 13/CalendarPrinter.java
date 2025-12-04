import java.util.Calendar;
import java.util.Scanner;

public class CalendarPrinter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the year: ");
        int inputYear = scanner.nextInt();

        System.out.print("Enter the month (1-12): ");
        int inputMonth = scanner.nextInt();

        if (inputMonth < 1 || inputMonth > 12) {
            System.out.println("Invalid month input!");
        } else {
            Calendar cal = Calendar.getInstance();
            cal.set(inputYear, inputMonth - 1, 1);

            int totalDays = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
            int firstDayOfWeek = cal.get(Calendar.DAY_OF_WEEK);

            System.out.println("Su\tMo\tTu\tWe\tTh\tFr\tSa");

            for (int space = 1; space < firstDayOfWeek; space++) {
                System.out.print("\t");
            }

            for (int day = 1; day <= totalDays; day++) {
                System.out.print(day + "\t");
                if ((firstDayOfWeek - 1 + day) % 7 == 0) {
                    System.out.println();
                }
            }

            System.out.println();
        }

        scanner.close();
    }
}
