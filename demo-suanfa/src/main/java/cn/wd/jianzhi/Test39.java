package cn.wd.jianzhi;

import java.util.Stack;

public class Test39 {
    public static void main(String[] args) {
        int[] arr = new int[]{3, 2, 5, 4, 6, 1, 4, 2};
        square(arr);
    }

    public static int square(int[] arr) {
        Stack<Integer> stack = new Stack<>();
        int[] left = new int[arr.length];
        int[] right = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            left[i] = -1;
        }
        for (int i = 0; i < arr.length; i++) {
            right[i] = arr.length;
        }

        for (int i = 0; i < arr.length; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
                right[stack.pop()] = i;
            }
            if (!stack.isEmpty()) {
                left[i] = stack.peek();
            }
            stack.push(i);
        }
        System.out.println();
        return 0;
    }
}
