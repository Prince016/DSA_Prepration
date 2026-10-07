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

//    ---------------------------------------------
	public int maxProduct2(int[] nums) {

		int max = nums[0];
		int min = nums[0];
		int result = nums[0];

		for (int i = 1; i < nums.length; i++) {

			int num = nums[i];

			int tempMax = Math.max(num, Math.max(max * num, min * num));

			int tempMin = Math.min(num, Math.min(max * num, min * num));

			max = tempMax;
			min = tempMin;

			result = Math.max(result, max);
		}

		return result;
	}

	public static void main(String[] args) {
		Maximum_Product_Subarray obj = new Maximum_Product_Subarray();

		int[] arr = { 2, 3, -2, 4 };
		System.out.println("Result --> " + obj.maxProduct(arr));
	}
}
