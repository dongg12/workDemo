package cn.wd.jianzhi;

import java.util.ArrayList;
import java.util.List;

public class Test09 {
    public static void main(String[] args) {
        int[] arr = new int[]{10,5,2,6};
        List<List<Integer>> list = new ArrayList<>();
        int max = 1;
        findMin(list,max,arr,0,new ArrayList<>());
        System.out.println(list);
    }


    public static void findMin(List<List<Integer>> list,int max,int[] arr,int start,List<Integer> result){
        if (max >= 100){
            return;
        }
        if (max < 100 && result.size() != 0){
            list.add(new ArrayList<>(result));
        }
        for (int i = start; i < arr.length; i++) {
            result.add(arr[i]);
            max *= arr[i];
            findMin(list,max,arr,i + 1,result);
            max /= arr[i];
            result.remove(result.size() - 1);
        }
    }
}
