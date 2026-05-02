package cn.wd.jianzhi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Test34 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("offer");
        list.add("is");
        list.add("coming");
        String str = "zyxwvutsrqponmlkjihgfedcba";
        System.out.println(isCorrect(list,str));
    }


    public static boolean isCorrect(List<String> list,String s){
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i),i);
        }
        int length = 0;
        for (String string : list) {
            length = Math.max(string.length(), length);

        }

        for (int i = 0; i < length; i++) {
            int pre = Integer.MAX_VALUE;
            for (int j = 0; j < list.size(); j++) {
                String listStr = list.get(j);
                if (j >= listStr.length()){
                    continue;
                }
                if (pre > map.get(listStr.charAt(i))){
                    return false;
                }
                pre = map.get(listStr.charAt(i));
            }
        }
        return true;
    }
}
