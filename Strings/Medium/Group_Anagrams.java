package Strings.Medium;

import java.util.ArrayList;
import java.util.List;

public class Group_Anagrams {

	public List<List<String>> groupAnagrams(String[] strs) {

		List<List<String>> ans = new ArrayList<>();

		return ans;
	}

	public static void main(String[] args) {
		Group_Anagrams obj = new Group_Anagrams();
		String[] str = { "eat", "tea", "tan", "ate", "nat", "bat" };

		List<List<String>> result = obj.groupAnagrams(str);

		System.out.println("result -> " + result);
	}
}
