package cn.wd.zhenti;

public class Test07 {
    public static void main(String[] args) {
        int[] arr = new int[]{0, 1, 2, 3, 2, 1, 0};
        System.out.println(findFen(arr));
    }

    public static int findFen(int[] arr){

        int sum = 0;
        for (int i = 1; i < arr.length; i++) {
            int current = arr[i];
            int pre = arr[i - 1];
            if (current > pre){
                sum += (current - pre) * 2;
            }else {
                sum += (pre - current);
            }
        }
        return sum;
    }
}
