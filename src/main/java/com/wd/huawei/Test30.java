package com.wd.huawei;

import java.util.*;

/**
 * 给定一个数组，编写一个函数来计算它的最大N个数与最小N个数的和。你需要对数组进行去重。
 * 说明：数组中数字范围[0, 1000]最大N个数与最小N个数不能有重叠，如有重叠，输入非法返回-1输入非法返回-1
 */
public class Test30 {
    public static void main(String[] args) {
        int[] ints = {1, 2, 3, 4, 5, 6, 7, 8};
        System.out.println(maxAndMinSum(ints,1));
    }

    public static int maxAndMinSum(int[] nums, int n) {
        ArrayDeque<Integer> arrayDeque = new ArrayDeque<>();
        Arrays.sort(nums);
        for(Integer num : nums){
            if (arrayDeque.contains(num)){
                continue;
            }
            arrayDeque.add(num);
        }

        if (arrayDeque.size()< 2*n){
            return -1;
        }
        int sum = 0;
        for(int i = 0; i < n; i++){
            sum += arrayDeque.pollFirst();
            sum += arrayDeque.pollLast();
        }
        return sum;
    }
}
