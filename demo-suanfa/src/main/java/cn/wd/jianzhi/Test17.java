package cn.wd.jianzhi;

public class Test17 {
    public static void main(String[] args) {
        System.out.println(findString("ADDBANCADE", "ABCE"));
    }

    public static String findString(String s1, String s2) {
        int[] arr = new int[26];
        for (int i = 0; i < s2.length(); i++) {
            arr[s2.charAt(i) - 'A']++;
            arr[s1.charAt(i) - 'A']--;
        }
        int start = 0;
        int length = Integer.MAX_VALUE;
        if (isCorrect(arr)) {
            return s1.substring(0, s2.length());
        }
        int left = 0;
        int right = s2.length();
        while (right < s1.length()) {
            arr[s1.charAt(right) - 'A']--;
            if (!isCorrect(arr)) {
                right++;
            } else {
                while (isCorrect(arr)) {
                    if (right - left + 1 < length) {
                        length = right - left + 1;
                        start = left;
                    }
                    arr[s1.charAt(left++) - 'A']++;
                }
                right++;
            }
        }
        return s1.substring(start, length + start);

    }

    public static boolean isCorrect(int[] arr) {
        for (int j : arr) {
            if (j > 0) return false;
        }
        return true;
    }
}
