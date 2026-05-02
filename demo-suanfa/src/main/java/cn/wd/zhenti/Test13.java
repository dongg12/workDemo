package cn.wd.zhenti;

public class Test13 {
    public static void main(String[] args) {
// 测试用例1：常规场景
        int[] gems1 = {1, 2, 3, 4, 5};
        int value1 = 9;
        System.out.println("测试用例1最大购买数量：" + maxGemCount(gems1, value1)); // 预期3（[2,3,4]和为9）

        // 测试用例2：存在高价宝石
        int[] gems2 = {5, 1, 3, 10, 2};
        int value2 = 7;
        System.out.println("测试用例2最大购买数量：" + maxGemCount(gems2, value2)); // 预期3（[1,3,2]和为6）

        // 测试用例3：无法购买任何宝石
        int[] gems3 = {6, 7, 8};
        int value3 = 5;
        System.out.println("测试用例3最大购买数量：" + maxGemCount(gems3, value3)); // 预期0

        // 测试用例4：单颗宝石
        int[] gems4 = {4};
        int value4 = 4;
        System.out.println("测试用例4最大购买数量：" + maxGemCount(gems4, value4)); // 预期1

        // 测试用例5：所有宝石和≤value
        int[] gems5 = {1, 1, 1, 1};
        int value5 = 10;
        System.out.println("测试用例5最大购买数量：" + maxGemCount(gems5, value5)); // 预期4
    }

    public static int maxGemCount(int[] arr, int value) {
        int left = 0;
        int sum = 0;
        int count = Integer.MIN_VALUE;
        for (int right = 0; right < arr.length;right++) {
            sum += arr[right];
            while (value < sum && left <= right){
                sum -= arr[left];
                left++;
            }
            count = Math.max(count,right - left + 1);

        }
        return count;
    }

}
