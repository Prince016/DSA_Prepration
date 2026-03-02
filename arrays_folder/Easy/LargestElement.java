 package arrays_folder.Easy;

public class LargestElement {

    public static int LargestArrayElement(int[] nums) {
        int n = nums.length;
        int max = nums[0];
        for (int i = 0; i < n; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {3, 3, 0, 99, -40};
        System.out.println("Largest element: " + LargestArrayElement(arr));

    }
}
