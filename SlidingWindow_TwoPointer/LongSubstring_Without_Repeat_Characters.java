package SlidingWindow_TwoPointer;

import java.util.Arrays;

public class LongSubstring_Without_Repeat_Characters {

    // ------------------------   brute force
    public static int lengthOfLongestSubstring(String s) {

        int n = s.length();
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            int[] hash = new int[256];
            Arrays.fill(hash, 0);

            for (int j = i; j < n; j++) {
                if (hash[s.charAt(j)] == 1) break;
                hash[s.charAt(j)] = 1;

                int len = j - i + 1;
                maxLen = Math.max(maxLen, len);
            }
        }
        return maxLen;
    }

//  ------------------------------  Optmial solution

    public static int lengthOfLongestSubstring2(String s) {
        int n = s.length();
        int HashLen = 256;
        int[] hash = new int[HashLen];
        Arrays.fill(hash, -1);

        int l = 0, r = 0, maxLen = 0;
        while (r < n) {
            if (hash[s.charAt(r)] >= l) {
                l =hash[s.charAt(r)] + 1;
            }

            int len = r - l + 1;
            maxLen = Math.max(len, maxLen);

            hash[s.charAt(r)] = r;
            r++;
        }

        return maxLen;
    }

    public static void main(String[] args) {

        String s = "abcabcbb";
        System.out.println("Result -> " + lengthOfLongestSubstring(s));
    }
}
