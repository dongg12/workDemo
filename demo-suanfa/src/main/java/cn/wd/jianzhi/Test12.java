package cn.wd.jianzhi;

public class Test12 {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 7, 3, 6, 2, 9};
        System.out.println(findIndex(arr));
    }


    public static int findIndex(int[] arr) {
        int sumLeft = 0;
        int sum = 0;
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        for (int i = 0; i < arr.length; i++) {
            if (i != 0) {
                sumLeft += arr[i - 1];
            }
            sum -= arr[i];
            if (sum == sumLeft) {
                index = i;
            }
        }
        return index;
    }
}
