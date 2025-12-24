package arrays_folder.Medium;

import java.util.ArrayList;

public class Rearrange_Array_Elements_by_Sign {


    //    ***********************************************************************************
    //    ************ < First Variety ( like equal post and negative)  >**************
    //    ***********************************************************************************

    //    --------------------< My solution >----  TC- O(n) + O(n)= O(2n) , SC-O(n)-------
    public int[] rearrangeArray_myans(int[] nums) {
        int n = nums.length;
        int posArr[] = new int[n / 2];
        int negArr[] = new int[n / 2];
        int p = 0, m = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] >= 0) {
                posArr[p] = nums[i];
                p++;
            } else {
                negArr[m] = nums[i];
                m++;
            }
        }


        int j = 0, k = 0;
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) {
                nums[i] = posArr[j];
                j++;
            } else {
                nums[i] = negArr[k];
                k++;
            }
        }

        return nums;
    }

    //---------------------------------< Optimal Solution  >------- TC- O(n) , SC-O(n) --------------------
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int posIndex = 0, negIndex = 1;

        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                ans[posIndex] = nums[i];
                posIndex += 2;
            } else {
                ans[negIndex] = nums[i];
                negIndex += 2;
            }
        }
        return ans;
    }

    //    ***********************************************************************************
    //    ************ < Seoncd Variety ( not like equal post and negative and
    //        if some left them place them in last )  >**************
    //    ***********************************************************************************

    public int[] rearrangeArray2(int[] nums) {
        int n = nums.length;
        ArrayList<Integer> posArr = new ArrayList<>();
        ArrayList<Integer> negArr = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                posArr.add(nums[i]);
            } else {
                negArr.add(nums[i]);
            }
        }

        if (posArr.size() > negArr.size()) {
            for (int i = 0; i < negArr.size(); i++) {
                nums[2 * i] = posArr.get(i);
                nums[2 * i + 1] = negArr.get(i);
            }
//      --------- now the what left so for that index  start from
            int index = 2 * negArr.size();
            for (int i = negArr.size(); i < posArr.size(); i++) {
                nums[index] = posArr.get(i);
                index++;
            }

        } else {
            for (int i = 0; i < posArr.size(); i++) {
                nums[2 * i] = posArr.get(i);
                nums[2 * i + 1] = negArr.get(i);
            }
//      --------- now the what left so for that index  start from
            int index = 2 * posArr.size();
            for (int i = posArr.size(); i < negArr.size(); i++) {
                nums[index] = negArr.get(i);
                index++;
            }
        }

        return nums;
    }


    public static void main(String[] args) {
        Rearrange_Array_Elements_by_Sign obj = new Rearrange_Array_Elements_by_Sign();

        int[] arr = {3, 1, -2, -5, 2, -4};

        int ans[] = obj.rearrangeArray2(arr);

        for (int i : ans) {
            System.out.print(i + ", ");
        }

    }
}
