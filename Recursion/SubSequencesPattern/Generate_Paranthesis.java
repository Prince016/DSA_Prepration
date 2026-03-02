package Recursion.SubSequencesPattern;

import java.util.ArrayList;
import java.util.List;

public class Generate_Paranthesis {

    public void backtracking(String s, int open, int closed, int total, List<String> res) {

        if (s.length() == 2 * total) {
            res.add(s);
            return;
        }

        if (open < total) {
            backtracking(s + "(", open + 1, closed, total, res);
        }
        if (closed < open) {
            backtracking(s + ")", open, closed + 1, total, res);
        }

    }

    public List<String> generateParenthesis(int n) {

        List<String> res = new ArrayList<>();
        backtracking("", 0, 0, n, res);
        return res;
    }


    public static void main(String[] args) {

        Generate_Paranthesis obj = new Generate_Paranthesis();

        List<String> result = obj.generateParenthesis(3);
        for (String s : result) {
            System.out.println(s);
        }


    }
}
