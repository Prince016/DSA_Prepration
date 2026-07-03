package arrays_folder.Medium;

public class Maximum_Product_Subarray {

	public int maxProduct(int[] nums) {
		int maxProd = Integer.MIN_VALUE;
		int n = nums.length;
		int prefix = 1;
		int suffix = 1;

		for (int i = 0; i < n; i++) {
			if (prefix == 0)
				prefix = 1;
			if (suffix == 0)
				suffix = 1;

			prefix *= nums[i];
			suffix *= nums[n - i - 1];

			maxProd = Math.max(maxProd, Math.max(prefix, suffix));
		}
		return maxProd;
	}

	public static void main(String[] args) {
		Maximum_Product_Subarray obj = new Maximum_Product_Subarray();

		int[] arr = { 2, 3, -2, 4 };
		System.out.println("Result --> " + obj.maxProduct(arr));
	}
}
