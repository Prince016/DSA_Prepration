package arrays_folder.Medium;

public class Longest_Repeating_Character_Replacement {

	public int characterReplacement(String s, int k) {

		int freq[] = new int[26];
		int l = 0, r = 0;
		int maxFreq = 0;
		int maxLen = 0;

		while (r < s.length()) {
			freq[s.charAt(r) - 'A']++;
			maxFreq = Math.max(maxFreq, freq[s.charAt(r) - 'A']);

			if ((r - l + 1) - maxFreq > k) {
				freq[s.charAt(l) - 'A']--;
				l++;
			}
			maxLen = Math.max(maxLen, (r - l + 1));
			r++;
		}
		return maxLen;
	}

	public static void main(String[] args) {
		Longest_Repeating_Character_Replacement obj = new Longest_Repeating_Character_Replacement();

		String s = "ABAB";
		int k = 2;

		System.out.println(("Result --> " + obj.characterReplacement(s, k)));

	}
}
