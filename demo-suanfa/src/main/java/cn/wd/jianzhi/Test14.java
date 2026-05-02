package cn.wd.jianzhi;

import cn.hutool.socket.aio.AioClient;

public class Test14 {
    public static void main(String[] args) {

    }

    public static boolean judgeTrue(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        int[] arr = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            arr[c - 'a']++;
        }

        for (int i = 0; i < s1.length(); i++) {
            char c = s2.charAt(i);
            arr[c - 'a']--;
        }
        if (isAllZero(arr)){
            return true;
        }

        for (int i = s1.length(); i < s2.length(); i++) {
            arr[s2.charAt(i) - 'a']--;
            arr[s2.charAt(i- s1.length()) - 'a']++;
            if (isAllZero(arr)){
                return true;
            }
        }
        return false;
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
