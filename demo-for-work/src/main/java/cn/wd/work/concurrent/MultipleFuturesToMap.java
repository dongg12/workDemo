package cn.wd.work.concurrent;

import com.google.common.collect.Lists;

import java.util.*;
import java.util.concurrent.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MultipleFuturesToMap {
    public static void main(String[] args) throws Exception {

        // 核心线程数
        int corePoolSize = 5;
        // 最大线程数
        int maxPoolSize = 10;
        // 空闲线程存活时间
        long keepAliveTime = 60L;
        // 时间单位
        TimeUnit unit = TimeUnit.SECONDS;
        // 工作队列
        BlockingQueue<Runnable> workQueue = new LinkedBlockingQueue<>(100);
        // 线程工厂
        ThreadFactory threadFactory = Executors.defaultThreadFactory();
        // 拒绝策略
        RejectedExecutionHandler handler = new ThreadPoolExecutor.AbortPolicy();

        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                corePoolSize,
                maxPoolSize,
                keepAliveTime,
                unit,
                workQueue,
                threadFactory,
                handler
        );

        List<String> list = new ArrayList<>();
        list.add("1");
        list.add("2");
        list.add("3");
        list.add("4");
        list.add("5");
        list.add("6");
        list.add("7");

        List<List<String>> collect = Lists.partition(list, 1).parallelStream().
                map(item -> CompletableFuture.supplyAsync(() -> {
                    if (item.contains("1")){
                        try {
                            Thread.sleep(2000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }

                    if (item.contains("2")){
                        try {
                            Thread.sleep(3000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    return item;
                },executor)).map(MultipleFuturesToMap::getFuture).collect(Collectors.toList());
        System.out.println(collect);

    }

    private static List<String> getFuture(CompletableFuture<List<String>> future){
        try {
            return future.get();
        } catch (Exception e) {
            return null;
        }
    }
}