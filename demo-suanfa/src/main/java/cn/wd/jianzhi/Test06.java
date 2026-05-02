package cn.wd.jianzhi;

public class Test06 {
    public static void main(String[] args) {
        int[] arr = new int[]{1,2,4,6,8};
        System.out.println(findSum(arr,8));
    }

    public static int[] findSum(int[] arr,int k){
        int left = 0;
        int right = arr.length - 1;
        while (left <= right){
            int i1 = arr[left];
            int i2 = arr[right];
            if (i1 + i2 > k){
                right--;
            }else if (i1 + i2 < k){
                left++;
            }else {
                return new int[]{left,right};
            }
        }
        return new int[2];
    }
}
