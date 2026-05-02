package cn.wd.zhenti;

public class MaxServerLanV2 {
    private static int[][] directions = new int[][]{{0, -1}, {0, 1}, {-1, 0}, {1, 0}};
    private static int sum = 0;

    public static void main(String[] args) {
// 测试用例1
        int[][] grid1 = {
                {1, 1, 1},
                {1, 1, 0},
                {0, 1, 1}
        };
        System.out.println("测试用例1最大局域网大小：" + findMax(grid1));
    }


    public static int findMax(int[][] arr) {
        boolean[][] visited = new boolean[arr.length][arr[0].length];

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if (visited[i][j] || arr[i][j] == 0) {
                    continue;
                }
                int max = dfs(i, j, visited, arr);
                sum = Math.max(max, sum);
            }
        }
        return sum;
    }

    public static int dfs(int startX, int startY, boolean[][] visited, int[][] arr) {
        if (startX < 0 || startY < 0
                || startX >= arr.length || startY >= arr[0].length || visited[startX][startY] || arr[startX][startY] == 0) {
            return 0;
        }
        visited[startX][startY] = true;
        int count = 1;
        for (int k = 0; k < directions.length; k++) {
            int[] direction = directions[k];
            int x = direction[0];
            int y = direction[1];
            count += dfs(startX + x, startY + y, visited, arr);
        }
        return count;
    }
}
