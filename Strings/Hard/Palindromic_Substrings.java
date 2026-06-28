package Strings.Hard;

public class Palindromic_Substrings {

	public int expand(String s, int l, int r) {
		int count = 0;
		while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
			l--;
			r++;
			count++;
		}
		return count;
	}

	public int countSubstrings(String s) {
		int res = 0;
		int n = s.length();
		for (int i = 0; i < n; i++) {
			res += expand(s, i, i);
			res += expand(s, i, i + 1);
		}

		return res;
	}

	public static void main(String[] args) {
		Palindromic_Substrings obj = new Palindromic_Substrings();
		String s = "abc";
		System.out.println("Result -> " + obj.countSubstrings(s));
	}
}
