package Strings.Easy;

import java.util.HashMap;

public class IsomorphicString {


    public static boolean isIsomorphic(String s, String t) {
        HashMap<Character, Character> strMap = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char l = s.charAt(i);
            char r = t.charAt(i);
            if (strMap.containsKey(l)) {
                if (strMap.get(l) != r) {
                    return false;
                }
            } else if (strMap.containsValue(r)) {
                return false;
            }
            strMap.put(l, r);
        }
        return true;
    }

    public static void main(String[] args) {
//        String s1 = "egg", s2 = "add";
        String s1 = "foo", s2 = "bar";
        System.out.println("Result -> " + isIsomorphic(s1, s2));
    }
}
