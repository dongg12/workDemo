package cn.wd.zhenti;

import java.util.Arrays;

public class KingGloryTeamSplit {
    public static void main(String[] args) {
        // 示例输入（可替换为任意10个参赛者的评分）
        int[] scores = {5, 1, 8, 3, 4, 6, 7, 10, 9, 2};
        int minDiff = calculateMinTeamDiff(scores);
        System.out.println("两组实力差的绝对值：" + minDiff);
    }

    /**
     * 计算10人分两队（每队5人）的最小实力差
     * @param scores 10名参赛者的评分数组
     * @return 最小实力差绝对值
     */
    public static int calculateMinTeamDiff(int[] scores) {
        // 1. 合法性校验（确保输入为10个元素）
        if (scores == null || scores.length != 10) {
            throw new IllegalArgumentException("必须输入10名参赛者的评分");
        }

        // 2. 计算总评分
        int totalSum = Arrays.stream(scores).sum();
        // 目标：找到5个元素的和，尽可能接近totalSum/2
        int targetHalf = totalSum / 2;
        int selectCount = 5; // 每队5人

        // 3. 初始化动态规划数组：dp[i][j]表示选i个元素时的最大和为j
        // 行：选中元素个数（0~5），列：可能的和（0~targetHalf）
        int[][] dp = new int[selectCount + 1][targetHalf + 1];

        // 4. 遍历每个评分，更新dp数组（0-1背包思路，逆序更新避免重复选择）
        for (int score : scores) {
            // 元素个数逆序（从5到1），避免同一元素被多次选中
            for (int i = selectCount; i >= 1; i--) {
                // 和逆序（从targetHalf到score），避免越界
                for (int j = targetHalf; j >= score; j--) {
                    // 状态转移：选当前score 或 不选当前score，取最大值
                    dp[i][j] = Math.max(dp[i][j], dp[i - 1][j - score] + score);
                }
            }
        }

        // 5. 找到选5个元素时的最大和
        int maxSum5 = dp[selectCount][targetHalf];
        // 6. 计算最小实力差
        return Math.abs(totalSum - 2 * maxSum5);
    }
}
