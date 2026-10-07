package arrays_folder.Medium;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Majority_Element_II {

//  -----------   Better solution --------------------------------------
	public List<Integer> majorityElement(int[] nums) {
		int n = nums.length;
		int threshold = n / 3;
		HashMap<Integer, Integer> map = new HashMap<>();
		List<Integer> list = new ArrayList<>();

		for (int i = 0; i < n; i++) {
			map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
		}

		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			if (entry.getValue() > threshold) {
				list.add(entry.getKey());
			}
			if (list.size() == 2) {
				break;
			}
		}

		return list;
	}

	// ----------- Optimal solution --------------------------------------
	public List<Integer> majorityElement2(int[] nums) {
		int n = nums.length;
		int count1 = 0;
		int count2 = 0;
		int ele1 = nums[0];
		int ele2 = nums[0];
		int threshold = n / 3;
		List<Integer> list = new ArrayList<>();

		for (int num : nums) {
			if (num == ele1)
				count1++;
			else if (num == ele2)
				count2++;
			else if (count1 == 0) {
				count1 = 1;
				ele1 = num;
			} else if (count2 == 0) {
				count2 = 1;
				ele2 = num;
			} else {
				count1--;
				count2--;
			}
		}

		int verified1 = 0;
		int verified2 = 0;
		for (int num : nums) {
			if (ele1 == num)
				verified1++;
			else if (ele2 == num)
				verified2++;
		}
		if (verified1 > threshold)
			list.add(ele1);
		if (verified2 > threshold && ele1 != ele2)
			list.add(ele2);

		return list;
	}

	public static void main(String[] args) {
		Majority_Element_II obj = new Majority_Element_II();

		int[] nums = { 1, 2, 3, 1, 2, 1, 2, 4, 2, 1 };

		System.out.println(obj.majorityElement(nums));
		System.out.println(obj.majorityElement2(nums));

	}
}
