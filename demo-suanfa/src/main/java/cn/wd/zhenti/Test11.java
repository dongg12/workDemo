package cn.wd.zhenti;

import java.util.*;

public class Test11 {
    public static void main(String[] args) {
        int[] arr2 = new int[]{5, 3, 9, 5, 7, 2};
        System.out.println(find(arr2));
    }


    public static List<Integer> find(int[] arr){
        // value - count
        HashMap<Integer, Integer> map1 = new HashMap<>();
        // value - index
        HashMap<Integer, Integer> map2 = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            map1.put(arr[i],map1.getOrDefault(arr[i],0) + 1);
            map2.putIfAbsent(arr[i],i);
        }
        PriorityQueue<Integer> queue = new PriorityQueue<>(((o1, o2) -> {
            if (!Objects.equals(map1.get(o1), map1.get(o2))) return map1.get(o2) - map1.get(o1);
            return map2.get(o1) - map2.get(o2);
        }));
        queue.addAll(map1.keySet());
        while (!queue.isEmpty()){
            System.out.println(queue.poll());
        }
        return null;
    }
}
