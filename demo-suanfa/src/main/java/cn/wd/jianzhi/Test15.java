package cn.wd.jianzhi;

import java.util.ArrayList;
import java.util.List;

public class Test15 {
    public static void main(String[] args) {
        String s1 = "abc";
        String s2 = "cbadabacg";
        System.out.println(findIndex(s1, s2));
    }

    public static List<Integer> findIndex(String s1, String s2) {
        List<Integer> list = new ArrayList<>();
        int[] arr = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            arr[s1.charAt(i) - 'a']++;
            arr[s2.charAt(i) - 'a']--;
        }
        if (isAllZero(arr)) {
            list.add(0);
        }

        for (int i = s1.length(); i < s2.length(); i++) {
            arr[s2.charAt(i) - 'a']--;
            arr[s2.charAt(i - s1.length()) - 'a']++;
            if (isAllZero(arr)) list.add(i - s1.length() + 1);
        }
        return list;
    }


    public static boolean isAllZero(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                return false;
            }
        }
        return true;
    }
}
