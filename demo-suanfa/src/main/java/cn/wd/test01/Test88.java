package cn.wd.test01;

public class Test88 {
    public static void main(String[] args) {
        int[] arr = new int[]{1,100,1,1,100,1};
        System.out.println(minCost(arr));
    }

    public static int minCost(int[] arr) {
        int length = arr.length;
        int[] dp = new int[length + 1];
        dp[0] = arr[0];
        dp[1] = arr[1];
        for (int i = 2; i < length; i++) {
            dp[i] = Math.min(dp[i - 1], dp[i - 2]) + arr[i];
        }

        return Math.min(dp[length - 1], dp[length - 2]);
    }
}
