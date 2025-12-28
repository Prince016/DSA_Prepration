package Strings.Medium;

public class Maximum_Nesting_Depth_of_the_Parentheses {


//    ---------> My Solution <----------------
    public int maxDepth(String s) {

        int depth = 0;
        int count = 0;
        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                count++;
            } else if (ch == ')') {
                depth = Math.max(depth, count);
                count--;
            }
        }
        return depth;
    }

    public static void main(String[] args) {
        Maximum_Nesting_Depth_of_the_Parentheses obj = new Maximum_Nesting_Depth_of_the_Parentheses();

        String s = "(1+(2*3)+((8)/4))+1";
        System.out.println("Result --> " + obj.maxDepth(s));
    }
}
