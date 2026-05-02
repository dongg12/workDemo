package cn.wd.jianzhi;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Test37 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(4);
        list.add(5);
        list.add(-6);
        list.add(4);
        list.add(8);
        list.add(-5);
        caculate(list);
    }

    public static int caculate(List<Integer> list) {
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < list.size(); i++) {
            if (stack.isEmpty()) {
                stack.push(list.get(i));
            } else {
                while (!stack.isEmpty() && stack.peek() > 0 && list.get(i) < 0 && -list.get(i) > stack.peek()) {
                    stack.pop();
                }
                if (stack.isEmpty()){
                    stack.push(list.get(i));
                }else {
                    if ((stack.peek() > 0 && list.get(i) > 0)
                            || (stack.peek() < 0 && list.get(i) < 0)
                            || (stack.peek() < 0 && list.get(i) > 0)){
                        stack.push(list.get(i));
                    }
                    if (stack.peek() > 0 && list.get(i) < 0 && -list.get(i) == stack.peek()){
                        stack.pop();
                    }
                }
            }
        }
        return 0;
    }
}
