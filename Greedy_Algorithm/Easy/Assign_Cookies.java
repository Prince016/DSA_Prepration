package Greedy_Algorithm.Easy;

import java.util.Arrays;

public class Assign_Cookies {

    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int n = g.length;
        int m = s.length;

        int gIndex = 0;
        int sIndex = 0;

        while (gIndex < n && sIndex < m) {
            if (g[gIndex] <= s[sIndex]) {
                gIndex++;
            }
            sIndex++;
        }
        return gIndex;
    }


    public static void main(String[] args) {
        Assign_Cookies obj = new Assign_Cookies();

        int[] student = {1, 2, 3};
        int[] cookie = {1, 1};

        int result = obj.findContentChildren(student, cookie);
        System.out.println("Maximum number of content students: " + result);

    }
}
