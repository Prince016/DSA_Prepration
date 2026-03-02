package arrays_folder.Easy;

import java.util.ArrayList;

public class UnionOfArrays {

    public static void unionArray(int[] nums1, int[] nums2) {

        int n = nums1.length, m = nums2.length;
        int i = 0, j = 0;
        ArrayList<Integer> union = new ArrayList<>();

        while (i < n && j < m) {

            if (nums1[i] <= nums2[j]) {
                if (union.isEmpty() || union.getLast() != nums1[i]) {
                    union.add(nums1[i]);
                }
                i++;
            } else {
                if (union.isEmpty() || union.getLast() != nums2[j]) {
                    union.add(nums2[j]);
                }
                j++;
            }
        }


        while (j < m) {
            if (union.getLast() != nums2[j]) {
                union.add(nums2[j]);
                j++;
            }
        }

        while (i < n) {
            if (union.getLast() != nums1[i]) {
                union.add(nums1[i]);
                i++;
            }
        }

        System.out.println(union);

    }

    public static void main(String[] args) {

        int[] a1 = {1, 2, 3, 4, 5};
        int[] a2 = {1, 2, 7};


        unionArray(a1, a2);

    }
}
