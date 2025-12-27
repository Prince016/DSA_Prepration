package Strings.Easy;

public class ValidAnagram {

    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        for (int i = 0; i < t.length(); i++) {
            freq[t.charAt(i) - 'a']--;
        }

        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }


    public static void main(String[] args) {

//        String s1 = "anagram", s2 = "nagaram";
        String s1 = "rat", s2 = "car";
        System.out.println("Result --> " + isAnagram(s1, s2));
    }
}
