package cn.wd.zhenti;

/**
 * 给定一个字符串，只包含字母和数字，按要求找出字符串中的最长（连续）子串的长度，字符串本身是其最长的子串，子串要求：
 * 1、 只包含1个字母(a~z, A~Z)，其余必须是数字；
 * 2、 字母可以在子串中的任意位置；
 * 如果找不到满足要求的子串，如全是字母或全是数字，则返回-1。
 */
public class Test04 {
    public static void main(String[] args) {
        System.out.println(findMax("a12345"));
        System.out.println(findMax("123B456789"));
        System.out.println(findMax("1a23b4567"));
        System.out.println(findMax("a"));

    }


    public static int findMax(String s) {
        int left = 0;
        int max = Integer.MIN_VALUE;
        int count = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (Character.isAlphabetic(c)) {
                count++;
                if (count != 1) {
                    while (!Character.isAlphabetic(s.charAt(left))) left++;
                    left++;
                    count--;
                }
            }
            if (count == 1 && right - left + 1 != 1) max = Math.max(right - left + 1, max);
        }
        return max == Integer.MIN_VALUE ? -1 : max;
    }
}
