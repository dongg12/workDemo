package cn.wd.zhenti;

import java.util.LinkedList;
import java.util.Queue;

public class Test15 {
    public static void main(String[] args) {

    }

    private static final int[][] directions = new int[][]{{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public static int findMaxCandy(int startX, int startY, int endX, int endY,
                                   int[][] arr) {
        int[][] visited = new int[arr.length][arr[0].length];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                visited[i][j] = -1;
            }
        }
        int[][] maxCandy = new int[arr.length][arr[0].length];
        int max = 0;
        Queue<int[]> queue = new LinkedList<>();
        int[] node = {startX, startY};
        queue.offer(node);
        while (!queue.isEmpty()) {
            int[] poll = queue.poll();
            int x = poll[0];
            int y = poll[1];
            int currentStep = visited[x][y];
            int currentCandy = maxCandy[x][y];
            int maxCandyNum = max + arr[x][y];
            if (maxCandyNum > maxCandy[x][y]) {
                maxCandy[x][y] = maxCandyNum;
                for (int i = 0; i < directions.length; i++) {
                    int[] direction = directions[0];
                    int newX = x + direction[0];
                    int newY = y + direction[1];
                    if (newX < 0 || newY < 0 || newX >= arr.length
                            || newY >= arr[0].length || arr[newX][newY] == -1) {
                        continue;
                    }
                    int nextStep = currentStep + 1;
                    int nextCandy = currentCandy + arr[newX][newY];
                    if (visited[newX][newY] == -1) {
                        visited[newX][newY] = nextStep;
                        maxCandy[newX][newY] = nextCandy;
                        queue.offer(new int[]{newX, newY});
                    } else if (visited[newX][newY] == nextStep && maxCandy[newX][newY] < nextCandy) {
                        maxCandy[newX][newY] = nextCandy;
                        queue.offer(new int[]{newX, newY});
                    }


                }
            }
        }
        return maxCandy[endX][endY];
    }
}
