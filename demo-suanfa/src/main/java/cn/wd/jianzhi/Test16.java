package cn.wd.jianzhi;

import java.util.HashSet;

public class Test16 {
    public static void main(String[] args) {
        System.out.println(findShort("babccabd"));
    }

    public static int findShort(String s){
        HashSet<Character> set = new HashSet<>();
        int left = 0;
        int right = 0;
        int max = Integer.MIN_VALUE;
        while (right < s.length()){
            if (set.add(s.charAt(right))){
                max =Math.max(right - left + 1,max);
                right++;
            }else {
                set.remove(s.charAt(left));
                left++;
            }
        }
        return max;
    }
}
