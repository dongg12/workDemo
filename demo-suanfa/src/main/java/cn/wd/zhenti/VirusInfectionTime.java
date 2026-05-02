package cn.wd.zhenti;

import java.util.*;

/**
 * 病毒感染局域网所有电脑的最短时间（Dijkstra算法实现）
 */
public class VirusInfectionTime {

    /**
     * 核心方法：计算感染所有电脑的最少时间
     * @param times 传播时间数组，格式：times[i] = {i, j, t} 表示i感染j需要t时间
     * @param n 电脑总数（编号0~n-1）
     * @param start 初始感染的电脑编号
     * @return 感染所有电脑的最少时间；若有电脑无法感染返回-1
     */
    public int networkInfectionTime(int[][] times, int n, int start) {
        // 步骤1：构建邻接表（图的存储）
        // adj.get(u) 存储所有 <v, t>，表示u→v耗时t
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : times) {
            int u = edge[0];
            int v = edge[1];
            int t = edge[2];
            adj.get(u).add(new int[]{v, t});
        }

        // 步骤2：Dijkstra算法计算源节点到所有节点的最短时间
        // dist[i] 表示start到i的最短感染时间，初始为无穷大
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[start] = 0; // 初始节点感染时间为0

        // 优先队列（小顶堆）：存储 <当前节点, 已耗时>，按耗时升序排列
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{start, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int currNode = curr[0];
            int currTime = curr[1];

            // 剪枝：当前耗时已大于已知最短时间，无需处理
            if (currTime > dist[currNode]) {
                continue;
            }

            // 遍历当前节点的所有邻接节点
            for (int[] neighbor : adj.get(currNode)) {
                int nextNode = neighbor[0];
                int cost = neighbor[1];
                int newTime = currTime + cost;

                // 找到更短的传播时间，更新并加入队列
                if (newTime < dist[nextNode]) {
                    dist[nextNode] = newTime;
                    pq.offer(new int[]{nextNode, newTime});
                }
            }
        }

        // 步骤3：统计结果
        int maxTime = 0;
        for (int time : dist) {
            // 存在无法感染的电脑
            if (time == Integer.MAX_VALUE) {
                return -1;
            }
            // 取最大的最短时间（最后一台被感染的电脑耗时）
            maxTime = Math.max(maxTime, time);
        }

        return maxTime;
    }

    // 测试示例
    public static void main(String[] args) {
        VirusInfectionTime solution = new VirusInfectionTime();

        // 测试用例1：3台电脑，0→1耗时2，0→2耗时5，1→2耗时1
        // 0到1最短时间2，0到2最短时间3（0→1→2），最大时间3 → 返回3
        int[][] times1 = {{0, 1, 2}, {0, 2, 5}, {1, 2, 1}};
        System.out.println("测试用例1结果：" + solution.networkInfectionTime(times1, 3, 0)); // 输出3

        // 测试用例2：4台电脑，0→1耗时1，0→2耗时3，2→3耗时1，1→3无连接
        // 0到1:1，0到2:3，0到3:4（0→2→3），最大时间4 → 返回4
        int[][] times2 = {{0, 1, 1}, {0, 2, 3}, {2, 3, 1}};
        System.out.println("测试用例2结果：" + solution.networkInfectionTime(times2, 4, 0)); // 输出4

        // 测试用例3：3台电脑，0→1耗时2，1→2无连接，0→2无连接
        // 电脑2无法感染 → 返回-1
        int[][] times3 = {{0, 1, 2}};
        System.out.println("测试用例3结果：" + solution.networkInfectionTime(times3, 3, 0)); // 输出-1
    }
}
