package arrays_folder.Easy;

public class MovesZeroes {

    public static void moveZeroes(int[] nums) {

        int j = -1, n = nums.length;

        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                j = i;
                break;
            }
        }

        if (j == -1) {
            return;
        }

        for (int i = j + 1; i < n; i++) {
            if (nums[i] != 0) {
                int temp = nums[j];
                nums[j] = nums[i];
                nums[i] = temp;
                j++;
            }
        }

        for (int num : nums) {
            System.out.print(num + ",");
        }

    }

    public static void main(String[] args) {


        int[] arr = {0, 1, 0, 3, 12};
//        int[] arr = {4, 1, 6, 3, 12};
        moveZeroes(arr);

    }
}
