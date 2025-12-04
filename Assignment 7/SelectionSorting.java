import java.util.*;

public class SelectionSorting {

    public static void swapElements(int[] numbers, int firstIndex, int secondIndex) {
        int temp = numbers[firstIndex];
        numbers[firstIndex] = numbers[secondIndex];
        numbers[secondIndex] = temp;
    }

    public static void main(String[] args) {
        System.out.println("\n===== SELECTION SORT DEMO =====\n");

        int[] dataArray = { 12, 5, -7, 3, 9, 0, 8 };
        int length = dataArray.length;

        System.out.println("Array before sorting: " + Arrays.toString(dataArray));

        for (int i = 0; i < length - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < length; j++) {
                if (dataArray[j] < dataArray[minIndex]) {
                    minIndex = j;
                }
            }

            swapElements(dataArray, i, minIndex);
        }

        System.out.println("Array after sorting:  " + Arrays.toString(dataArray));
        System.out.println();
    }
}
