package cn.wd.jianzhi;

import java.util.HashMap;

public class Test10 {
    public static void main(String[] args) {
        int[] arr = new int[]{1,1,1};
        System.out.println(find(arr, 2));
    }

    public static int find(int[] arr,int k){
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            map.put(sum,map.getOrDefault(sum,0) + 1);
        }

        int count = 0;
        int sumV2 = 0;
        for (int i = 0; i < arr.length; i++) {
            sumV2 += arr[i];
            if (sumV2 == k) count++;
            count += map.getOrDefault(k - sumV2,0);
        }
        return count;
    }
}
