package arrays_folder.Medium;

import java.util.*;

public class Array_3Sum {

	public List<List<Integer>> threeSum(int[] nums) {
		int n = nums.length;
		Arrays.sort(nums);
		List<List<Integer>> ans = new ArrayList<>();

		for (int i = 0; i < n; i++) {

			if (i > 0 && nums[i] == nums[i - 1])
				continue;

			int j = i + 1;
			int k = n - 1;

			while (j < k) {
				int sum = nums[i] + nums[j] + nums[k];
				if (sum < 0) {
					j++;
				} else if (sum > 0) {
					k--;
				} else {
					ans.add(Arrays.asList(nums[i], nums[j], nums[k]));
					j++;
					k--;
					while (j < k && nums[j] == nums[j - 1])
						j++;
					while (j < k && nums[k] == nums[k + 1])
						k--;
				}
			}
		}
		return ans;
	}

	public static void main(String[] args) {
		int[] arr = { -1, 0, 1, 2, -1, -4 };
		int n = arr.length;
		Array_3Sum obj = new Array_3Sum();
		List<List<Integer>> res = obj.threeSum(arr, n);

		for (List<Integer> triplet : res) {
			for (int num : triplet)
				System.out.print(num + " ");
			System.out.println();
		}
	}
}
