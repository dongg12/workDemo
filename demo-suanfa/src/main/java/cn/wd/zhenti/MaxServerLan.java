package cn.wd.zhenti;

public class MaxServerLan {
    // 定义上下左右四个方向（行偏移、列偏移）
    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    private static int n; // 矩阵行数
    private static int m; // 矩阵列数
    private static boolean[][] visited; // 访问标记矩阵
    private static int[][] grid; // 服务器网格矩阵

    /**
     * 统计最大局域网服务器数量（DFS 解法）
     * @param serverGrid 服务器位置矩阵（1=有服务器，0=无服务器）
     * @return 最大局域网包含的服务器个数
     */
    public static int maxLanSizeDFS(int[][] serverGrid) {
        if (serverGrid == null || serverGrid.length == 0 || serverGrid[0].length == 0) {
            return 0;
        }

        n = serverGrid.length;
        m = serverGrid[0].length;
        grid = serverGrid;
        visited = new boolean[n][m];
        int maxSize = 0; // 记录最大局域网大小

        // 遍历矩阵中的每一个单元格
        for (int i = 0; i < n; i++) {
            for (int j = 0;     j < m; j++) {
                // 仅处理未访问且有服务器的单元格
                if (!visited[i][j] && grid[i][j] == 1) {
                    int currentLanSize = dfs(i, j); // 遍历当前局域网，返回大小
                    maxSize = Math.max(maxSize, currentLanSize); // 更新最大值
                }
            }
        }

        return maxSize;
    }

    /**
     * DFS 递归遍历，统计当前局域网的大小
     * @param i 当前单元格行索引
     * @param j 当前单元格列索引
     * @return 当前局域网的服务器个数
     */
    private static int dfs(int i, int j) {
        // 边界判断：行/列越界、已访问、无服务器，返回 0
        if (i < 0 || i >= n || j < 0 || j >= m || visited[i][j] || grid[i][j] == 0) {
            return 0;
        }

        // 标记当前单元格为已访问，避免重复统计
        visited[i][j] = true;
        int currentSize = 1; // 当前单元格是服务器，计数初始化为 1

        // 递归遍历四个方向的紧邻单元格
        for (int[] dir : DIRECTIONS) {
            int newI = i + dir[0];
            int newJ = j + dir[1];
            currentSize += dfs(newI, newJ); // 累加连通的服务器个数
        }

        return currentSize;
    }

    // 测试示例
    public static void main(String[] args) {
        // 测试用例1
        int[][] grid1 = {
                {1, 1, 1},
                {1, 1, 0},
                {0, 1, 1}
        };
        System.out.println("测试用例1最大局域网大小：" + maxLanSizeDFS(grid1)); // 输出：5
//
//        // 测试用例2
//        int[][] grid2 = {
//                {0, 1, 0},
//                {0, 0, 0},
//                {1, 1, 1}
//        };
//        System.out.println("测试用例2最大局域网大小：" + maxLanSizeDFS(grid2)); // 输出：3
//
//        // 测试用例3（无服务器）
//        int[][] grid3 = {
//                {0, 0, 0},
//                {0, 0, 0}
//        };
//        System.out.println("测试用例3最大局域网大小：" + maxLanSizeDFS(grid3)); // 输出：0
    }
}
