package com.wd.huawei;


import jdk.nashorn.internal.ir.annotations.Ignore;

/*
    宝宝和妈妈参加亲子游戏，在一个二维矩阵（N*N）的格子地图上，宝宝和妈妈抽签决定各自的位置，地图上每个格子有不同的糖果数量，部分格子有障碍物。
    游戏规则是妈妈必须在最短的时间（每个单位时间只能走一步）到达宝宝的位置，路上的所有糖果都可以拿走，不能走障碍物的格子，只能上下左右走。
    请问妈妈在最短到达宝宝位置的时间内最多拿到多少糖果（优先考虑最短时间到达的情况下尽可能多拿糖果）。
 */
public class Test29 {
    public static void main(String[] args) {

    }

    // arr存储的是 时间数 和 糖果数
    public void bfs(int currentX,int currentY,int times,int candyNum,int bound,int[] arr,int[] babyPosition,boolean[][] visitedArr,char[][] dp){
        if (currentX >= bound || currentX < 0 || currentY < 0 || currentY >= bound || dp[currentY][currentX] == 'X') {
            return;
        }
        int y = babyPosition[0];
        int x = babyPosition[1];
        if (currentX == x && currentY == y){ // 说明找到baby的位置了
            int minTime = arr[0];
            if (times < minTime){
                arr[0] = times;
                arr[1] = candyNum;
            }else if (times == minTime){
                arr[1] = Math.max(arr[1],candyNum);
            }
            return;
        }

        if (visitedArr[currentY][currentX]){

        }
        visitedArr[currentY][currentX] = true;




    }
}
