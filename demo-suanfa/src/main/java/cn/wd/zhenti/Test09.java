package cn.wd.zhenti;

import java.util.Arrays;

public class Test09 {

    public static void main(String[] args) {
        System.out.println(findOu("oooo"));
        System.out.println(findOu("aobocodoe"));
        System.out.println(findOu(""));
        System.out.println(findOu("a"));
        System.out.println(findOu("o"));
        System.out.println(findOu("oooxooo"));
    }


    public static int findOu(String s){
        int[] state = new int[2];
        Arrays.fill(state,-2);
        state[0] = -1;
        int currentState = 0;
        int maxLength = Integer.MIN_VALUE;

        for (int i = 0; i < s.length() * 2; i++) {
            int current = i % s.length();
            char c = s.charAt(current);

            if (c == 'o'){
                currentState ^= 1;
            }


            if (state[currentState] != -2){
                int length = i - state[currentState];
                if (length <= s.length()){
                    maxLength = Math.max(maxLength,length);
                }
            }else {
                if (i < s.length()){
                    state[currentState] = i;
                }
            }
        }
        return maxLength;

    }
}
