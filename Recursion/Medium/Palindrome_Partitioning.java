package Recursion.Medium;

import java.util.ArrayList;
import java.util.List;

public class Palindrome_Partitioning {

	public boolean isPalindrom(String s, int start, int end) {

		while (start < end) {
			if (s.charAt(start) == s.charAt(end)) {
				start++;
				end--;
			} else {
				return false;
			}
		}
		return true;
	}

	public void backtracking(int index, String s, List<String> curr, List<List<String>> res) {
		if (index == s.length()) {
			res.add(new ArrayList<>(curr));
			return;
		}

		for (int i = index; i < s.length(); i++) {
			if (isPalindrom(s, index, i)) {

				curr.add(s.substring(index, i+1));
				backtracking(i + 1, s, curr, res);
//                because we want curr to be empty to explore new index or new area
				curr.removeLast();

			}
		}

	}

	public List<List<String>> partition(String s) {
		List<List<String>> res = new ArrayList<>();
		List<String> curr = new ArrayList<>();
		backtracking(0, s, curr, res);
		return res;
	}

	public static void main(String[] args) {
		Palindrome_Partitioning obj = new Palindrome_Partitioning();
		String s = "aab";
		List<List<String>> ans = obj.partition(s);

		System.out.println("Result -->" + "\n" + ans);
	}
}
