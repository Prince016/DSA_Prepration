package arrays_folder.Easy;

public class ReverseArray {

    public static int[] reverse(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n / 2; i++) {
            int temp = nums[i];
            nums[i] = nums[n - 1 - i];
            nums[n - 1 - i] = temp;
        }
        return nums;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3};
        int[] resultArr = ReverseArray.reverse(arr);
        ;
        for (int num : resultArr) {
            System.out.print(num + " ");
        }
    }
}
