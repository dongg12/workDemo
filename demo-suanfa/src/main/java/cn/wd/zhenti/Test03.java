package cn.wd.zhenti;


import java.util.Stack;

/**
 * 在学校中，N个小朋友站成一队，第i个小朋友的身高为height[i]，
 * 第i个小朋友可以看到的第一个比自己身高更高的小朋友j，那么j是i的好朋友(要求j > i)。
 * 请重新生成一个列表，对应位置的输出是每个小朋友的好朋友位置，如果没有看到好朋友，请在该位置用0代替。
 * 小朋友人数范围是 [0, 40000]。
 */
public class Test03 {
    public static void main(String[] args) {
        int[] height = new int[]{130, 120, 140, 110, 150};
        System.out.println(findFriend(height));
    }

    public static int[] findFriend(int[] height) {
        int[] friends = new int[height.length];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < height.length; i++) {
            while (!stack.isEmpty() && height[stack.peek()] < height[i]) {
                friends[stack.pop()] = i;
            }
            stack.push(i);
        }
        return friends;
    }
}
