package cn.wd.test01;

public class Test02 {
    public static void main(String[] args) {
        String str1 = "101";
        String str2 = "101";
        System.out.println(getStr(str1, str2));
    }

    public static String getStr(String str1, String str2) {
        int l1 = str1.length();
        int l2 = str2.length();

        int count = 0;
        StringBuffer s1 = new StringBuffer();
        int c3 = 0;
        while (count < l1 || count < l2) {
            int c1 = l1 - count > 0 ? str1.charAt(l1 - count - 1) - '0' : 0;
            int c2 = l2 - count > 0 ? str2.charAt(l2 - count - 1) - '0' : 0;
            int c4 = c1 + c2 + c3;
            c3 = 0;
            if (c4 >= 2) {
                c3 = 1;
                if (c4 == 2) {
                    s1.append("0");
                } else {
                    s1.append("1");
                }
            } else {
                s1.append("1");
            }
            count++;
        }
        if (c3 != 0) {
            s1.append("1");
        }
        return s1.reverse().toString();
    }
}
