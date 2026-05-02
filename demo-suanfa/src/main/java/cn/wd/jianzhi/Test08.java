package cn.wd.jianzhi;

public class Test08 {
    public static void main(String[] args) {
        int[] arr = new int[]{5,1,4,3};
        System.out.println(findShort(arr,7));
    }
    public static int findShort(int[] arr,int k){
        int left = 0;
        int right = 0;
        int min = Integer.MAX_VALUE;
        int sum = 0;
        while (left <= right && right < arr.length){
            sum += arr[right];
            while (sum >= k){
                min = Math.min(min,right - left + 1);
                sum -= arr[left++];
            }
            right++;
        }
        return min;
    }
}
