package cn.wd.zhenti;

public class Test10 {
    public static void main(String[] args) {
        int[] arr1 = new int[]{1,2,3,4,5,6,7};
        int[] arr2 = new int[]{10,20,30};
        int[] arr3 = new int[]{8,9,10,11};
        int[] arr4 = new int[]{1,3,5,7,9};
        int[] arr5 = new int[]{100};

        int jump1 = 2;
        int jump2 = 1;
        int jump3 = 3;
        int jump4 = 2;
        int jump5 = 10000;

        int left1 = 3;
        int left2 = 5;
        int left3 = 0;
        int left4 = 1;
        int left5 = 1;

        System.out.println(sumOfLeft(arr1,jump1,left1));
        System.out.println(sumOfLeft(arr2,jump2,left2));
        System.out.println(sumOfLeft(arr3,jump3,left3));
        System.out.println(sumOfLeft(arr4,jump4,left4));
        System.out.println(sumOfLeft(arr5,jump5,left5));
    }


    public static int sumOfLeft(int[] nums,int jump,int left){
        int sum = nums.length;
        if (nums.length <= left) return sum;
        int index = 0;
        int distance = jump + 1;
        while (sum > left && index < nums.length){
            sum -= 1;
            index += distance;
        }
        return sum;
    }
}
