package cn.wd.jianzhi;

public class Test18 {
    public static void main(String[] args) {
        System.out.println(isCorrect("abba"));
    }

    public static boolean isCorrect(String str) {
        int left = 0;
        int right = str.length() - 1;
        for (; left <= right; left++, right--) {
            if (str.charAt(left) != str.charAt(right)) return false;
        }
        return true;
    }

}
