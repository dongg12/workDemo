package cn.wd.test01;

import java.util.Arrays;

public class Test90 {
    public static void main(String[] args) {
        int[] arr = new int[]{2, 3, 4, 5, 3};
        System.out.println(maxSteal(arr));
    }

    public static int maxSteal(int[] arr) {
        int[] a1 = Arrays.copyOfRange(arr, 0, arr.length - 2);
        int[] a2 = Arrays.copyOfRange(arr, 1, arr.length - 1);
        return Math.max(maxStealV2(a1), maxStealV2(a2));

    }


    public static int maxStealV2(int[] arr) {
        int[] dp = new int[arr.length];
        dp[0] = arr[0];
        dp[1] = Math.max(arr[0], arr[1]);
        for (int i = 2; i < arr.length; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + arr[i]);
        }
        return dp[arr.length - 1];
    }
}
