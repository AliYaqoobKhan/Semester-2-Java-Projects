import java.util.*;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] numbers = { 0, 2, 5, 9, 8, 2, -3 };
        Arrays.sort(numbers);

        System.out.println("\nArray: " + Arrays.toString(numbers));

        int length = numbers.length;
        int occurrences = 0;

        System.out.print("\nEnter your target: ");
        int target = scanner.nextInt();

        int low = 0;
        int high = length - 1;
        int mid = 0;

        while (low <= high && occurrences == 0) {
            mid = low + (high - low) / 2;

            if (numbers[mid] == target) {
                System.out.print("\nTarget found at index '" + mid + "'");
                occurrences++;

                int left = mid - 1;
                while (left >= 0 && numbers[left] == target) {
                    System.out.print("\nTarget also found at index '" + left + "'");
                    left--; 
                    occurrences++;
                }

                int right = mid + 1;
                while (right < length && numbers[right] == target) {
                    System.out.print("\nTarget also found at index '" + right + "'");
                    right++; 
                    occurrences++;
                }
                break;
            } else if (numbers[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (occurrences > 0) {
            System.out.println("\n\nTarget occurs '" + occurrences + "' time(s).\n");
        } else {
            System.out.println("\n\nTarget not found in the array!\n");
        }

        scanner.close();
    }
}
