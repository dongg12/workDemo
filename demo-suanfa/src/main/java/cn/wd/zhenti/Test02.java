package cn.wd.zhenti;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 给定一个数组，编写一个函数来计算它的最大 N 个数与最小 N 个数的和。你需要对数组进行去重。
 * 说明：
 * 数组中数字范围 [0, 1000]
 * 最大 N 个数与最小 N 个数不能有重叠，如有重叠，输入非法返回 - 1
 * 输入非法返回 - 1
 */
public class Test02 {
    public static void main(String[] args) {

    }

    public static int qrySum(int[] arr, int k) {
        List<Integer> list = new ArrayList<>();
        for (int j : arr) {
            list.add(j);
        }

        list = list.stream().sorted().distinct().collect(Collectors.toList());
        if (list.size() < 2 * k) return -1;
        int sum = 0;
        for (Integer i : list.subList(0, k)) {
            sum += i;
        }

        for (Integer i : list.subList(list.size() - k, list.size())) {
            sum += i;
        }
        return sum;
    }
}
