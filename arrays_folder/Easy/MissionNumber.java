package arrays_folder.Easy;

public class MissionNumber {

    public static int missingNumber(int[] nums) {

        int n = nums.length, sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        for (int i = 0; i < n; i++) {
            sum -= nums[i];
        }
        if (sum != 0) return sum;
        return -1;
    }

    public static void main(String[] args) {

//        int[] a = {3, 0, 1};
        int[] a = {3, 0, 1, 2, 5};

        System.out.println(missingNumber(a));
    }
}
