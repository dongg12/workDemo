package cn.wd.zhenti;

public class Test12 {
    public static void main(String[] args) {
        int[] arr1 = new int[]{2, 3, 5, 7, 11};
        int h = 6 ;
        System.out.println(find(arr1,h));
    }

    public static int find(int[] arr, int h) {
        int max = 0;
        for (int j : arr) {
            max = Math.max(j, max);
        }
        if (arr.length > h) {
            return 0;
        }
        return findIndex(0,max,arr,h);
    }

    public static int findIndex(int start, int end, int[] arr, int h) {
        if (start == end) {
            return start;
        }
        int middle = (start + end) / 2;
        if (need(arr, middle) > h) {
            return findIndex(middle + 1, end, arr, h);
        }
        return findIndex(start,middle - 1,arr,h);
    }


    public static int need(int[] arr, int n) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (n >= arr[i]) {
                sum++;
                continue;
            }
            sum = (arr[i] / n) + sum + 1;
        }
        return sum;
    }
}
