package arrays_folder.Medium;

public class Next_Permutation {
    public void nextPermutation(int[] nums) {

        int n = nums.length;
        int index = -1;

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            reverse(nums, 0, n - 1);
            return;
        }

        for (int i = n - 1; i > index; i--) {
            if (nums[i] > nums[index]) {
                swap(nums, i, index);
                break;
            }
        }

        reverse(nums, index + 1, n - 1);
    }

    public void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public void reverse(int[] arr, int start, int end) {
        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        Next_Permutation obj = new Next_Permutation();

        int[] nums = {1, 3, 2};
        obj.nextPermutation(nums);

        System.out.print("[ ");
        for (int num : nums) {
            System.out.print(num + ", ");
        }
        System.out.print("]");
    }
}
