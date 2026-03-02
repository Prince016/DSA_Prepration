package arrays_folder.Easy;

public class SecondLargestElement {
    public static int SecondLargestElement(int[] nums, int n) {
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (nums[i] > max) {
                secondMax = max;
                max = nums[i];
            } else if (nums[i] > secondMax && nums[i] != max) {
                secondMax = nums[i];
            }

        }

        return secondMax;
    }


    public static void main(String[] args) {

        int[] arr = {3, 4, 0, 99, -40};
        int length = arr.length;
        System.out.println("Second Largest element: " + SecondLargestElement(arr, length));
    }
}
