package Recursion.Medium;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class LetterCombinationsofaPhoneNumber {

	public void backtracking(int index, String current, String digits, List<String> result, HashMap<Character, String> map) {
       if(index==digits.length()){
           result.add(current);
           return;
       }
       Character num = digits.charAt(index);
       String letters = map.get(num);

       for(int i=0;i<letters.length();i++){
           Character ch = letters.charAt(i);
           backtracking(index+1,current+ch,digits,result,map);
       }
	}

	public List<String> letterCombinations(String digits) {
		List<String> result = new ArrayList<>();
		if (digits.isEmpty() || digits == null) {
			return result;
		}
		HashMap<Character, String> map = new HashMap<>();

        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

		backtracking(0,"", digits, result, map);
		return result;
	}

	public static void main(String[] args) {
		LetterCombinationsofaPhoneNumber obj = new LetterCombinationsofaPhoneNumber();

		String digit = "23";
		List<String> result = obj.letterCombinations(digit);

		System.out.println(result);
	}
}
