package arrays_folder;

public class RightRotation {

    static public void rotate(int[] nums, int k) {

        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();
        int n = nums.length;
        int i = 0, temp;
        while (i < k) {
            temp = nums[n - 1];
            for (int j = n - 2; j >= 0; j--) {
                nums[j + 1] = nums[j];
            }
            nums[0] = temp;
            i++;
        }

        for (int num : nums) {
            System.out.print(num + " ");
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};

        RightRotation.rotate(arr, 3);
    }
}





