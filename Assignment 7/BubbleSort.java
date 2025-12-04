import java.util.*;

public class BubbleSort{

    public static void swapElements(int[] numbers, int first, int second) {
        int temp = numbers[first];
        numbers[first] = numbers[second];
        numbers[second] = temp;
    }

    public static void main(String[] args) {
        System.out.println("\n===== BUBBLE SORT =====\n");

        int[] dataArray = { 15, -4, 23, 7, 0, 12, -9 };
        int length = dataArray.length;

        System.out.println("Array before sorting: " + Arrays.toString(dataArray));

        for (int i = 0; i < length - 1; i++) {
            for (int j = 0; j < length - 1 - i; j++) {
                if (dataArray[j] > dataArray[j + 1]) {
                    swapElements(dataArray, j, j + 1);
                }
            }
        }

        System.out.println("Array after sorting:  " + Arrays.toString(dataArray));
        System.out.println();
    }
}
