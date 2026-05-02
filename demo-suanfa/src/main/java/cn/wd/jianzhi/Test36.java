package cn.wd.jianzhi;

import org.checkerframework.checker.units.qual.A;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Test36 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("2");
        list.add("1");
        list.add("3");
        list.add("*");
        list.add("+");
        System.out.println(caculateNum(list));
    }

    public static int caculateNum(List<String> list) {
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < list.size(); i++) {
            String s = list.get(i);
            if (s.equals("*")) {
                stack.push(stack.pop() * stack.pop());
            }else if (s.equals("+")){
                stack.push(stack.pop() + stack.pop());
            }else {
                stack.push(Integer.parseInt(s));
            }
        }
        return stack.pop();
    }
}
