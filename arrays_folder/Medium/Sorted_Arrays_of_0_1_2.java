package arrays_folder.Medium;

public class Sorted_Arrays_of_0_1_2 {

//    -----------------------------------------------------------------------------
//    -----------> Will be doing With Dutch National  Flag Algorithm <-------------
//    -----------------------------------------------------------------------------

    public void sortColors(int[] nums) {
        int n = nums.length;
        int low = 0, mid = 0, high = n - 1;

        while (mid <= high) {
            if (nums[mid] == 0) {
                int temp = nums[mid];
                nums[mid] = nums[low];
                nums[low] = temp;
                low++;
                mid++;
            } else if (nums[mid] == 1) mid++;
            else {
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }
    }

    public static void main(String[] args) {
        Sorted_Arrays_of_0_1_2 obj = new Sorted_Arrays_of_0_1_2();


        int colors[] = {2, 0, 2, 1, 1, 0};

        obj.sortColors(colors);

        for (int n : colors) {
            System.out.print(n);
        }


    }
}
