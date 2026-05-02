package cn.wd.jianzhi;

import java.util.Stack;

public class Test38 {
    public static void main(String[] args) {
        int[] arr = new int[]{35,31,33,36,34};
        for (int i : dayTemperature(arr)) {
            System.out.println(i);
        }

    }



    public static int[] dayTemperature(int[] arr){
        int[] dp = new int[arr.length];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < arr.length; i++) {
            if (stack.isEmpty()){
                stack.push(i);
            }else {
                while (!stack.isEmpty() && arr[stack.peek()] < arr[i]){
                    Integer pop = stack.pop();
                    dp[pop] = i - pop;
                }
                stack.push(i);
            }
        }
        return dp;
    }
}
