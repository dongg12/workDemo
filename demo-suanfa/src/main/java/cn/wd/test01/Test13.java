package cn.wd.test01;

public class Test13 {

    public static void main(String[] args) {
        System.out.println(minFlipsMonoIncr("00100"));
    }
    public static int minFlipsMonoIncr(String s) {
        int ones = 0;    // 到目前为止'1'的个数
        int flips = 0;   // 到目前为止需要的最小翻转次数

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                ones++;
            } else {
                // 遇到'0'时，可以选择翻转这个'0'，或者翻转之前所有的'1'
                flips = Math.min(flips + 1, ones);
            }
        }

        return flips;
    }
}
