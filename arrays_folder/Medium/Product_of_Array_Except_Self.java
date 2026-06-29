package arrays_folder.Medium;

import java.util.ArrayList;
import java.util.Arrays;

public class Product_of_Array_Except_Self {

	public int[] productExceptSelf_1(int[] nums) {
		int n = nums.length;
		int ans[] = new int[n];
		int product = 1;
		for (int i : nums) {
			product *= i;
		}

		for (int i = 0; i < n; i++) {
			ans[i] = product / nums[i];
		}
		return ans;
	}

//	 -----------------> optimal solution  <----------------- 

	public int[] productExceptSelf(int[] nums) {
		int n = nums.length;
		int ans[] = new int[n];
		int product = 1;
		Arrays.fill(ans, 1);

		for (int i = 0; i < n; i++) {
			ans[i] = ans[i] * product;
			product = product * nums[i];
		}

		product = 1;

		for (int i = n - 1; i >= 0; i--) {
			ans[i] = ans[i] * product;
			product = product * nums[i];
		}
		return ans;
	}

	public static void main(String[] args) {
		Product_of_Array_Except_Self obj = new Product_of_Array_Except_Self();

		int[] arr = { 1, 2, 3, 4 };
		int[] result1 = obj.productExceptSelf_1(arr);
		int[] result = obj.productExceptSelf(arr);

		for (int num : result1) {
			System.out.print(num + " ");
		}
		System.out.println(" ------ ");
		for (int num : result) {
			System.out.print(num + " ");
		}
	}
}
