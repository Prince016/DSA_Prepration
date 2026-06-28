package Strings.Hard;

public class Minimum_Add_to_Make_Parentheses_Valid {

	public int minAddToMakeValid(String s) {
		int n = s.length();
		int res = 0;
		int count = 0;

		for (int i = 0; i < n; i++) {
			char c = s.charAt(i);
			if (c == '(') {
				count++;
			} else {
				count--;
				if (count < 0) {
					count = 0;
					res++;
				}
			}
		}
		return res + count;
	}

	public static void main(String[] args) {
		Minimum_Add_to_Make_Parentheses_Valid obj = new Minimum_Add_to_Make_Parentheses_Valid();

		String expression = "(()))(";

		int result = obj.minAddToMakeValid(expression);

		System.out.println("Minimum reversals required: " + result);

	}
}
