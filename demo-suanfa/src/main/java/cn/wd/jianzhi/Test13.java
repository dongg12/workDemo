package cn.wd.jianzhi;

public class Test13 {
    public static void main(String[] args) {

    }


    public static int querySum(int[][] arr, int[] a, int[] b) {
        int a1 = a[0];
        int a2 = a[1];

        int b1 = b[0];
        int b2 = b[1];

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (i >= a1 && j >= a2 && j <= b2 && i <= b1) {
                    sum += arr[i][j];
                }
            }
        }
        return sum;
    }
}
