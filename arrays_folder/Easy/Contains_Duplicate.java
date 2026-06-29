package arrays_folder.Easy;

import java.util.HashSet;

public class Contains_Duplicate {

	public boolean containsDuplicate(int[] nums) {
		HashSet<Integer> set = new HashSet<>();

		for (int num : nums) {
			set.add(num);
		}
		return set.size() != nums.length;
	}

	public static void main(String[] args) {
		Contains_Duplicate obj = new Contains_Duplicate();

		int[] arr = { 1, 2, 3, 1 };

		System.out.println("Result --> " + obj.containsDuplicate(arr));
	}
}
