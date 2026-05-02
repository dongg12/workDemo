package cn.wd.test01;

public class Test05 {
    public static void main(String[] args) {
        String[] arr = {"abcw","foo","bar","fxyz","abcdef"};
        System.out.println(getMax(arr));
    }


    public static int getMax(String[] arr) {
        int l1 = arr.length;
        boolean[][] booleans = new boolean[l1][26];
        for (int i = 0; i < arr.length; i++) {
            String str = arr[i];
            for (char c : str.toCharArray()) {
                booleans[i][c - 'a'] = true;
            }
        }

        int max = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                boolean hasSame = false;
                for (int k = 0; k < 26; k++) {
                    if (!hasSame && booleans[i][k] && booleans[j][k]) {
                        hasSame = true;
                    }
                }
                if (!hasSame){
                    max = Math.max(max,arr[i].length() * arr[j].length());
                    System.out.println(arr[i] + "," + arr[j]);
                }
            }
        }
        return max;
    }
}
