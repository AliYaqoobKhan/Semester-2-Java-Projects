public class MaxValue {
    public static void main(String[] args) {
        int[] nums = {5, 6, 2, 5, 1, 3, 34, 98, 1, 2, 65};
        System.out.println("Max value: " + max(nums, 0, 0));
    }

    public static int max(int[] arr, int big, int i) {
        if (i == arr.length) return big;
        int curr = arr[i] > big ? arr[i] : big;
        return max(arr, curr, i + 1);
    }
}

