package cn.wd.jianzhi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Test07 {
    public static void main(String[] args) {
        int[] arr = new int[]{-1, 0, 1, 2, -1, -4};
        Arrays.sort(arr);
        int pre = Integer.MAX_VALUE;
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (pre == arr[i]) {
                continue;
            }
            findSum(arr, arr[i], i, result);
            pre = arr[i];
        }
        System.out.println(result);
    }


    public static void findSum(int[] arr, int k, int noEqual, List<List<Integer>> result) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            if (noEqual == left) {
                left++;
                continue;
            }

            if (noEqual == right) {
                right--;
                continue;
            }

            int i1 = arr[left];
            int i2 = arr[right];
            if (i1 + i2 > -k) {
                right--;
            } else if (i1 + i2 < -k) {
                left++;
            } else {
                List<Integer> list = new ArrayList<>();
                list.add(i1);
                list.add(i2);
                list.add(arr[noEqual]);
                result.add(list);
                break;
            }
        }
    }
}
