package cn.wd.zhenti;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 亲子游戏：妈妈最短时间到达宝宝位置最多拿糖果
 */
public class MaxCandyInShortestPath {
    // 定义上下左右四个移动方向（行、列偏移量）
    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    /**
     * 计算妈妈最短时间到达宝宝位置能拿到的最大糖果数
     * @param grid N*N二维矩阵（-1表示障碍物，非负整数表示糖果数量）
     * @param startX 妈妈起始位置行索引
     * @param startY 妈妈起始位置列索引
     * @param endX 宝宝目标位置行索引
     * @param endY 宝宝目标位置列索引
     * @return 最短时间内最多能拿到的糖果数（无法到达返回-1）
     */
    public static int getMaxCandy(int[][] grid, int startX, int startY, int endX, int endY) {
        // 1. 参数合法性校验
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return -1;
        }
        int n = grid.length;
        // 校验矩阵是否为N*N，以及起始/目标位置是否在范围内
        if (grid[0].length != n || startX < 0 || startX >= n || startY < 0 || startY >= n
                || endX < 0 || endX >= n || endY < 0 || endY >= n) {
            return -1;
        }
        // 校验起始位置或目标位置是否为障碍物
        if (grid[startX][startY] == -1 || grid[endX][endY] == -1) {
            return -1;
        }

        // 2. 初始化辅助数组
        int[][] dist = new int[n][n];    // 记录每个格子的最短步数，-1表示未访问
        int[][] maxCandy = new int[n][n];// 记录每个格子在最短步数下的最大糖果数
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dist[i][j] = -1;
            }
        }

        // 3. 初始化队列和起始状态
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{startX, startY});
        dist[startX][startY] = 0;
        maxCandy[startX][startY] = grid[startX][startY];

        // 4. 执行BFS遍历
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int currX = curr[0];
            int currY = curr[1];

            // 提前终止：如果已访问到宝宝的位置，可直接跳出（BFS保证首次访问为最短步数）
            if (currX == endX && currY == endY) {
                break;
            }

            // 遍历四个移动方向
            for (int[] dir : DIRECTIONS) {
                int nextX = currX + dir[0];
                int nextY = currY + dir[1];

                // 校验相邻格子是否在矩阵范围内
                if (nextX >= 0 && nextX < n && nextY >= 0 && nextY < n) {
                    // 校验相邻格子是否为障碍物
                    if (grid[nextX][nextY] != -1) {
                        int newDist = dist[currX][currY] + 1;
                        int newCandy = maxCandy[currX][currY] + grid[nextX][nextY];

                        // 情况1：该格子未被访问过（首次访问，即为最短步数）
                        if (dist[nextX][nextY] == -1) {
                            dist[nextX][nextY] = newDist;
                            maxCandy[nextX][nextY] = newCandy;
                            queue.offer(new int[]{nextX, nextY});
                        }
                        // 情况2：该格子已被访问，但当前路径步数相同且糖果数更多（更新最优解）
                        else if (dist[nextX][nextY] == newDist && maxCandy[nextX][nextY] < newCandy) {
                            maxCandy[nextX][nextY] = newCandy;
                            // 重新入队，让后续格子基于该更优状态继续更新
                            queue.offer(new int[]{nextX, nextY});
                        }
                    }
                }
            }
        }

        // 5. 返回结果：若目标位置未被访问（无法到达）返回-1，否则返回最大糖果数
        return dist[endX][endY] == -1 ? -1 : maxCandy[endX][endY];
    }

    // 测试示例
    public static void main(String[] args) {
        // 构建测试矩阵（3*3）：-1为障碍物，其他为糖果数
        int[][] grid = {
                {1, 2, -1},
                {3, -1, 4},
                {5, 6, 7}
        };
        // 妈妈起始位置(0,0)，宝宝位置(2,2)
        int maxCandy = getMaxCandy(grid, 0, 0, 2, 2);
        System.out.println("最短时间内最多能拿到的糖果数：" + maxCandy);
        // 预期路径：(0,0) -> (1,0) -> (2,0) -> (2,1) -> (2,2)，糖果数：1+3+5+6+7=22
    }
}
