package Strings.Medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Group_Anagrams {

	public List<List<String>> groupAnagrams(String[] strs) {

		HashMap<String, List<String>> map = new HashMap();

		for (String str : strs) {
			char[] ch = str.toCharArray();
			Arrays.sort(ch);
			String key = new String(ch);

			if (!map.containsKey(key)) {
				map.put(key, new ArrayList<>());
			}
			map.get(key).add(str);
		}

		return new ArrayList<>(map.values());
	}

//  ------------> Optmize Solution <-----------------

	public List<List<String>> groupAnagrams1(String[] strs) {

		HashMap<String, List<String>> map = new HashMap();

		for (String str : strs) {
			int[] hash = new int[26];
			char[] ch = str.toCharArray();
			for (char i : ch) {
				hash[i - 'a']++;
			}
			StringBuilder s = new StringBuilder();
			for (int num : hash) {
				s.append(num);
				s.append('#');
			}

			String key = s.toString();

			if (!map.containsKey(key)) {
				map.put(key, new ArrayList<>());
			}
			map.get(key).add(str);
		}

		return new ArrayList<>(map.values());
	}

	public static void main(String[] args) {
		Group_Anagrams obj = new Group_Anagrams();
		String[] str = { "eat", "tea", "tan", "ate", "nat", "bat" };

		List<List<String>> result = obj.groupAnagrams(str);
		List<List<String>> result1 = obj.groupAnagrams1(str);

		System.out.println("result -> " + result);
		System.out.println("result -> " + result1);
	}
}
