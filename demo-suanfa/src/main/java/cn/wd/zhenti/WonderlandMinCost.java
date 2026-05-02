package cn.wd.zhenti;

/**
 * 游乐园购票最低消费（动态规划解法）
 */
public class WonderlandMinCost {

    /**
     * 核心方法：计算最低消费
     * @param prices 票价数组，顺序为[一日票, 三日票, 周票, 月票]
     * @param days 游玩日期数组（有序、无重复，如[1,3,5,10]）
     * @return 完成游玩计划的最低消费
     */
    public int minCostTickets(int[] prices, int[] days) {
        // 基础校验
        if (days == null || days.length == 0) {
            return 0;
        }
        if (prices == null || prices.length != 4) {
            throw new IllegalArgumentException("票价数组必须包含4个元素：[一日票, 三日票, 周票, 月票]");
        }

        int n = days.length;
        // dp[i]：覆盖前i个游玩日期（days[0]~days[i-1]）的最低消费
        int[] dp = new int[n + 1];
        // 初始条件：dp[0] = 0（无日期需覆盖，成本0）
        dp[0] = 0;

        // 遍历每个游玩日期，计算dp[i]
        for (int i = 1; i <= n; i++) {
            int currentDay = days[i - 1]; // 第i个游玩日期

            // 选择1：买一日票，覆盖当前日期
            int cost1 = dp[i - 1] + prices[0];

            // 选择2：买三日票，找到第一个不在[currentDay-2, currentDay]区间的日期下标j
            int j3 = findFirstNotInRange(days, i - 1, currentDay - 2);
            int cost3 = dp[j3 + 1] + prices[1];

            // 选择3：买周票，找到第一个不在[currentDay-6, currentDay]区间的日期下标j
            int j7 = findFirstNotInRange(days, i - 1, currentDay - 6);
            int cost7 = dp[j7 + 1] + prices[2];

            // 选择4：买月票，找到第一个不在[currentDay-29, currentDay]区间的日期下标j
            int j30 = findFirstNotInRange(days, i - 1, currentDay - 29);
            int cost30 = dp[j30 + 1] + prices[3];

            // dp[i]取四种选择的最小值
            dp[i] = Math.min(Math.min(cost1, cost3), Math.min(cost7, cost30));
        }

        return dp[n];
    }

    /**
     * 辅助方法：找到days中第一个小于等于`start`的日期的下标（二分查找，效率高）
     * @param days 游玩日期数组（有序）
     * @param endIdx 结束下标（当前日期的下标）
     * @param start 区间起始（如currentDay-2）
     * @return 第一个小于start的日期下标；若所有日期都≥start，返回-1
     */
    private int findFirstNotInRange(int[] days, int endIdx, int start) {
        // 二分查找：找最大的下标j，使得days[j] < start
        int left = 0, right = endIdx;
        int res = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (days[mid] < start) {
                res = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return res;
    }

    // 测试示例
    public static void main(String[] args) {
        WonderlandMinCost solution = new WonderlandMinCost();

        // 测试用例1：
        // 票价：[2, 5, 15, 45]（一日2，三日5，周15，月45）
        // 游玩日期：[1,4,6,7,8,20]
        // 最优方案：1-8日买周票（15），20日买一日票（2）→ 总计17
        int[] prices1 = {2, 5, 15, 45};
        int[] days1 = {1, 4, 6, 7, 8, 20};
        System.out.println("测试用例1最低消费：" + solution.minCostTickets(prices1, days1)); // 输出17

        // 测试用例2：
        // 票价：[3, 7, 18, 50]
        // 游玩日期：[1,2,3,4,5,6,7,8,9,10,30,31]
        // 最优方案：1-30日买月票（50），31日买一日票（3）→ 总计53
        int[] prices2 = {3, 7, 18, 50};
        int[] days2 = {1,2,3,4,5,6,7,8,9,10,30,31};
        System.out.println("测试用例2最低消费：" + solution.minCostTickets(prices2, days2)); // 输出53

        // 测试用例3：
        // 票价：[1, 2, 7, 20]
        // 游玩日期：[1,3,5]
        // 最优方案：买三日票（2）覆盖1-3，5买一日票（1）→ 总计3
        int[] prices3 = {1, 2, 7, 20};
        int[] days3 = {1,3,5};
        System.out.println("测试用例3最低消费：" + solution.minCostTickets(prices3, days3)); // 输出3
    }
}
