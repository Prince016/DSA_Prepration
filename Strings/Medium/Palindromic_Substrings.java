package Strings.Medium;

public class Palindromic_Substrings {

	public int check(String s, int l, int r) {
		int c = 0;
		while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
			l--;
			r++;
			c++;
		}
		return c;
	}

	public int countSubstrings(String s) {
		int ans = 0;
		for (int i = 0; i < s.length(); i++) {
			ans += check(s, i, i);
			ans += check(s, i, i + 1);
		}
		return ans;
	}

	public static void main(String[] args) {
		Palindromic_Substrings obj = new Palindromic_Substrings();

		String s = "abc";
		System.out.println("Result --> " + obj.countSubstrings(s));
	}
}
